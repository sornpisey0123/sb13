package com.istad.pisey.e_commerce.feature.media;

import com.istad.pisey.e_commerce.feature.media.dto.MediaResponse;
import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface MediaService {


    /**
     * Update is_draft status = true(bin)
     * @param name
     */
    void draftByName(String name);

    void deleteByName(String name);

    /**
     * @param pageNumber
     * @param pageSize
     * @return MediaResponse
     */
    Page<MediaResponse> findAll(int pageNumber, int pageSize);


    /**
     * Find media by name
     */
    MediaResponse findByName(String name);

    /**
     * Upload media(multiple)
     */

    List<MediaResponse> upload(List<MultipartFile> file);


    /**
     * Upload media(single)
     */

    MediaResponse upload(MultipartFile file);
}
