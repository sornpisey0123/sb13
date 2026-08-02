package com.istad.pisey.e_commerce.controller;


import com.istad.pisey.e_commerce.dto.MediaResponse;
import com.istad.pisey.e_commerce.dto.ProductResponse;
import com.istad.pisey.e_commerce.service.MediaService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/v1/medias")
@RequiredArgsConstructor
public class MediaController {

    private final MediaService mediaService;

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PutMapping("/{name}/is-draft")
    public void draftByName(@PathVariable String name){
        mediaService.draftByName(name);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{name}")
    public void deleteByName(@PathVariable String name){
        mediaService.deleteByName(name);
    }

    @GetMapping
    public Page<MediaResponse> findAll(
            @RequestParam(required = false, defaultValue = "0") Integer pageNumber,
            @RequestParam(required = false, defaultValue = "25") Integer pageSize
    ){
        return mediaService.findAll(pageNumber,pageSize);
    }

    @GetMapping("/{name}")
    public MediaResponse findByName(@PathVariable String name){
        return mediaService.findByName(name);
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public MediaResponse upload(@RequestPart MultipartFile file){
        return mediaService.upload(file);
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/multiples")
    public List<MediaResponse> upload(@RequestPart List<MultipartFile> files){
        return mediaService.upload(files);
    }

}
