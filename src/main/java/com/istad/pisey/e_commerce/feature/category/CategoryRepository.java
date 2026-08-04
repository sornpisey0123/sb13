package com.istad.pisey.e_commerce.feature.category;

import com.istad.pisey.e_commerce.feature.category.dto.CategoryResponse;
import com.istad.pisey.e_commerce.feature.category.dto.CreateCategoryRequest;
import com.istad.pisey.e_commerce.feature.category.dto.UpdateCategoryRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Integer> {
    // Auto generated queries
    // SELECT * FROM categories WHERE name = :name;
    // Derived Query Method - DQM
    Optional<Category> findByName(String name);

    // SELECT EXISTS(SELECT * FROM categories WHERE name = :name);
    boolean existsByName(String name);

    Optional<Category> findById(Integer id);

    Page<Category> findByNameContainingIgnoreCase(String name, Pageable pageable);


    interface CategoryService {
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

        Page<CategoryResponse> searchByName(String name, Pageable pageable);

    }
}
