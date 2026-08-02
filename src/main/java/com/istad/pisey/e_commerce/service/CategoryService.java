package com.istad.pisey.e_commerce.service;

import com.istad.pisey.e_commerce.dto.CategoryResponse;
import com.istad.pisey.e_commerce.dto.CreateCategoryRequest;
import com.istad.pisey.e_commerce.dto.UpdateCategoryRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface CategoryService {
    /**
     * កែប្រែព័ត៌មាន category តាមរយៈ id
     * @param id គឺតំណាង category
     * @param updateCategoryRequest ព័ត៌មាន category ថ្មី
     * @return CategoryResponse
     */
    CategoryResponse updateById(Integer id, UpdateCategoryRequest updateCategoryRequest);

    /**
     * Get all categories
     * @return Categories Response
     */
    Page<CategoryResponse> findAll(Pageable pageable);

    /**
     * Create category
     * @param createCategoryRequest
     * @return CategoryResponse
     */
    CategoryResponse createNew(CreateCategoryRequest createCategoryRequest);

    void deleteById(Integer id);

    CategoryResponse findById(Integer id);

}
