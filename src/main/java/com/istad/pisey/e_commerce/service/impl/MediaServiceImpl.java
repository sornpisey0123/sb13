package com.istad.pisey.e_commerce.service.impl;

import com.istad.pisey.e_commerce.dto.MediaResponse;
import com.istad.pisey.e_commerce.entity.Category;
import com.istad.pisey.e_commerce.entity.Media;
import com.istad.pisey.e_commerce.repository.MediaRepository;
import com.istad.pisey.e_commerce.service.MediaService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class MediaServiceImpl implements MediaService {

    @Value("${media.location}")
    private String mediaLocation;

    @Value("${media.client-path}")
    private String mediaClientPath;

    @Value("${media.base-uri}")
    private String mediaBaseUri;

    private final MediaRepository mediaRepository;

    private static final String measurement = "MB";


    @Override
    public void draftByName(String name) {
        Media media = mediaRepository.findByName(name)
                .orElseThrow(()-> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Media has not been found"
                ));
        media.setIsDraft(Boolean.TRUE);
        mediaRepository.save(media);
    }

    @Transactional
    @Override
    public void deleteByName(String name) {
        // Find if exist
        Media media = mediaRepository.findByName(name)
                .orElseThrow(
                        ()-> new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Media has not been found"
                        )
                );

        // Can not delete an image that is not in draft status
        if(!media.getIsDraft()){
            return;
        }

        // Delete from database
        mediaRepository.delete(media);

        // Delete from file system
        Path path = Paths.get(buildMediaPath(media.getName(), media.getExtension()));
        try {
            Files.delete(path);
        } catch (IOException e) {
            log.error(e.getMessage());
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Something went wrong"
            );
        }
    }

    @Override
    public Page<MediaResponse> findAll(int pageNumber, int pageSize) {
        Sort sortByIdDesc = Sort.by(Sort.Direction.DESC, "id");
        // To create pagination
        Pageable pageable = PageRequest.of(pageNumber, pageSize,sortByIdDesc);

        return mediaRepository.findByIsDraft(pageable, Boolean.FALSE)
                .map(this::buildMediaResponse);
    }

    @Override
    public MediaResponse findByName(String name) {

        Media media = mediaRepository.findByName(name)
                .orElseThrow(
                        () -> new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Media has not been found"
                        )
                );
        return buildMediaResponse(media);
    }

    @Transactional
    @Override
    public List<MediaResponse> upload(List<MultipartFile> files) {
        return files.stream()
                .map(this::upload)
                .toList();
    }

    @Transactional
    @Override
    public MediaResponse upload(MultipartFile file)  {


        // Todo
        // 1. Create path object
        // 2. Create file name
        String name = UUID.randomUUID().toString();
        // Get file extension
        int lastIndexDot = file.getOriginalFilename().lastIndexOf(".");
        String extension = file.getOriginalFilename().substring(lastIndexDot + 1);

        Path path = Paths.get(buildMediaPath(name, extension));
        log.info("Upload media location: {}" + path);

        // Copy
        // get

        try{
            Files.copy(file.getInputStream(), path);
        }catch (IOException e){
            log.error(e.getMessage());
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Media has been uploaded failed"
            );
        }

        // Save to database
        Media media = new Media();
        media.setName(name);
        media.setExtension(extension);
        media.setSize(file.getSize());
        media.setMediaType(file.getContentType());
        media.setIsDraft(false);

        mediaRepository.save(media);

        // Calculate size
        Float sizeAsMB = (float) media.getSize() / 1_000_000;

        return MediaResponse.builder()
                .id(media.getId())
                .name(media.getName())
                .extension(media.getExtension())
                .mediaType(media.getMediaType())
                .size(sizeAsMB)
                .measurement(measurement)
                .uri(buildMediaUri(media))
                .build();
    }
    private String buildMediaUri(Media media) {
        return mediaBaseUri +
                mediaClientPath +
                "/" + media.getName() +
                "." + media.getExtension();
    }
    private MediaResponse buildMediaResponse(Media media) {
        // 1MB = 1_000_000B
        return MediaResponse.builder()
                .id(media.getId())
                .name(media.getName())
                .extension(media.getExtension())
                .mediaType(media.getMediaType())
                .size((float) media.getSize() / 1_000_000)
                .measurement(measurement)
                .uri(buildMediaUri(media)) // http://localhost:1333/media/78689a24-551c-4575-9831-a4ec8e2bb0ef.png
                .build();
    }

    private String buildMediaPath(
            String mediaName,
            String mediaExtension
    ){
        return mediaLocation + mediaName + "." + mediaExtension;
    }

}
