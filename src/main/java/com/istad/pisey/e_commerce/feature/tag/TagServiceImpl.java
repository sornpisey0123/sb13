package com.istad.pisey.e_commerce.feature.tag;

import com.istad.pisey.e_commerce.feature.tag.dto.CreateTagRequest;
import com.istad.pisey.e_commerce.feature.tag.dto.TagResponse;
import com.istad.pisey.e_commerce.feature.tag.dto.UpdateTagRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class TagServiceImpl implements TagRepository.TagService {

    private final TagRepository tagRepository;
    private final TagMapper tagMapper;

    @Override
    public TagResponse createNew(CreateTagRequest createTagRequest) {
        if (tagRepository.existsByName(createTagRequest.name())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Tag with name '" + createTagRequest.name() + "' already exists"
            );
        }

        Tag tag = tagMapper.mapCreateTagRequestToTag(createTagRequest);
        tag.setIsDeleted(false);
        tag = tagRepository.save(tag);

        return tagMapper.mapTagToTagResponse(tag);
    }

    @Override
    public TagResponse findById(Integer id) {
        return tagRepository.findById(id)
                .map(tagMapper::mapTagToTagResponse)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Tag has not been found"
                ));
    }

    @Override
    public TagResponse updateById(Integer id, UpdateTagRequest updateTagRequest) {
        Tag tag = tagRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Tag has not been found"
                ));

        if (!tag.getName().equals(updateTagRequest.name()) && tagRepository.existsByName(updateTagRequest.name())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Tag with name '" + updateTagRequest.name() + "' already exists"
            );
        }

        tagMapper.fromUpdateTagRequest(updateTagRequest, tag);
        tag = tagRepository.save(tag);

        return tagMapper.mapTagToTagResponse(tag);
    }

    @Override
    public void deleteById(Integer id) {
        Tag tag = tagRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Tag has not been found"
                ));

        tagRepository.delete(tag);
    }

    @Override
    public Page<TagResponse> findAll(Pageable pageable) {
        Page<Tag> tags = tagRepository.findAll(pageable);
        return tags.map(tagMapper::mapTagToTagResponse);
    }

    @Override
    public Page<TagResponse> searchByName(String name, Pageable pageable) {
        Page<Tag> tags = tagRepository.findByNameContainingIgnoreCase(name, pageable);
        return tags.map(tagMapper::mapTagToTagResponse);
    }
}
