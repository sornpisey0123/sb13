package com.istad.pisey.e_commerce.feature.category;

import com.istad.pisey.e_commerce.feature.category.dto.CategoryResponse;
import com.istad.pisey.e_commerce.feature.category.dto.CreateCategoryRequest;
import com.istad.pisey.e_commerce.feature.category.dto.UpdateCategoryRequest;
import com.istad.pisey.e_commerce.feature.category.Category;
import com.istad.pisey.e_commerce.feature.category.CategoryMapper;
import com.istad.pisey.e_commerce.feature.category.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryRepository.CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @Override
    public CategoryResponse findById(Integer id) {

        return categoryRepository.findById(id)
                .map(categoryMapper::mapCategoryToCategoryResponse)
                .orElseThrow(
                        () -> new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Category has not been found"
                        )
                );
    }

    @Override
    public void deleteById(Integer id) {
        // Check exist
        Category category = categoryRepository.findById(id)
                .orElseThrow(()->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Category not found"
                        ));
        // delete
        categoryRepository.delete(category);

    }

    @Override
    public CategoryResponse createNew(CreateCategoryRequest createCategoryRequest) {
        // TODO:
        // 1. Validate all information form DTO
        // Validate category name (unique)
        Optional<Category> category = categoryRepository.findByName(createCategoryRequest.name());

        if (category.isPresent()) {
           throw new ResponseStatusException(
             HttpStatus.CONFLICT,
                   "Category is already exist"
           );
        }

        Category newCategory = categoryMapper.mapCreateCategoryRequestToCategory(createCategoryRequest);
        newCategory.setIsDeleted(false);

        // Validate parent category id
        if (createCategoryRequest.parentCategoryId() != null) {
            Category parentCategory = categoryRepository
                    .findById(createCategoryRequest.parentCategoryId())
                    .orElseThrow(()->
                            new ResponseStatusException(HttpStatus.NOT_FOUND
                                    ,"parent category not found")
                    );
            newCategory.setParentCategory(parentCategory);
        }

        newCategory = categoryRepository.save(newCategory);

        return categoryMapper.mapCategoryToCategoryResponse(newCategory);
    }

    @Override
    public CategoryResponse updateById(Integer id, UpdateCategoryRequest updateCategoryRequest) {
        // Validate category ID
        Category category = categoryRepository.findById(id)
                .orElseThrow(()->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Category has been not found"
                        )
                        );
        // Validate category name (prevent duplicated name)
        if (categoryRepository.existsByName(updateCategoryRequest.name())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Category already exists");
        }

        categoryMapper.toEntity(updateCategoryRequest, category);
        category = categoryRepository.save(category);

        return categoryMapper.mapCategoryToCategoryResponse(category);
    }

    @Override
    public Page<CategoryResponse> findAll(Pageable pageable) {
        // ទាញយកទិន្នន័យចេញពី database
        Page<Category> categories = categoryRepository.findAll(pageable);

        return categories.map(categoryMapper::mapCategoryToCategoryResponse);
        // បំលែង entity ទៅជា DTO
//        return categories.stream()
//                .map(categoryMapper::mapCategoryToCategoryResponse)
//                .toList();
    }

    @Override
    public Page<CategoryResponse> searchByName(String name, Pageable pageable) {
        Page<Category> categories = categoryRepository.findByNameContainingIgnoreCase(name, pageable);
        return categories.map(categoryMapper::mapCategoryToCategoryResponse);
    }

}
