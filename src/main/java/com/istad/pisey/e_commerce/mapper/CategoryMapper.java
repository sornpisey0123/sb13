package com.istad.pisey.e_commerce.mapper;

import  com.istad.pisey.e_commerce.dto.CategoryResponse;
import com.istad.pisey.e_commerce.dto.CreateCategoryRequest;
import com.istad.pisey.e_commerce.dto.UpdateCategoryRequest;
import com.istad.pisey.e_commerce.entity.Category;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.springframework.stereotype.Component;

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
