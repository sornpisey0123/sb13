package com.istad.pisey.e_commerce.feature.tag;

import com.istad.pisey.e_commerce.feature.tag.dto.CreateTagRequest;
import com.istad.pisey.e_commerce.feature.tag.dto.TagResponse;
import com.istad.pisey.e_commerce.feature.tag.dto.UpdateTagRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TagRepository extends JpaRepository<Tag, Integer> {

    Optional<Tag> findByName(String name);

    boolean existsByName(String name);

    Page<Tag> findByNameContainingIgnoreCase(String name, Pageable pageable);

    interface TagService {

        TagResponse createNew(CreateTagRequest createTagRequest);

        TagResponse findById(Integer id);

        TagResponse updateById(Integer id, UpdateTagRequest updateTagRequest);

        void deleteById(Integer id);

        Page<TagResponse> findAll(Pageable pageable);

        Page<TagResponse> searchByName(String name, Pageable pageable);
    }
}
