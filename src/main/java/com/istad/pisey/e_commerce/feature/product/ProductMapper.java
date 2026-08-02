package com.istad.pisey.e_commerce.feature.product;

import com.istad.pisey.e_commerce.feature.category.CategoryMapper;
import com.istad.pisey.e_commerce.feature.product.dto.CreateProductRequest;
import com.istad.pisey.e_commerce.feature.product.dto.ProductResponse;
import com.istad.pisey.e_commerce.feature.product.Product;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring",
uses = {CategoryMapper.class}
)
public interface ProductMapper {

    ProductResponse toProductResponse(Product product);
    Product toEntity(CreateProductRequest createProductRequest);

}
