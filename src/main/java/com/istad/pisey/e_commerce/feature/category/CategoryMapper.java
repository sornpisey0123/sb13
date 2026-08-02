package com.istad.pisey.e_commerce.feature.category;

import com.istad.pisey.e_commerce.feature.category.dto.CategoryResponse;
import com.istad.pisey.e_commerce.feature.category.dto.CreateCategoryRequest;
import com.istad.pisey.e_commerce.feature.category.dto.UpdateCategoryRequest;
import com.istad.pisey.e_commerce.feature.category.Category;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    // What is Source?
    // What is Target?
    Category toEntity(UpdateCategoryRequest dto);

    void toEntity(UpdateCategoryRequest dto, @MappingTarget Category category);

    Category mapCreateCategoryRequestToCategory(CreateCategoryRequest createCategoryRequest);

//    @Mapping(source = "name", target = "cateName")
    CategoryResponse mapCategoryToCategoryResponse(Category category) ;

}
