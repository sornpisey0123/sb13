package com.istad.pisey.e_commerce.mapper;

import com.istad.pisey.e_commerce.dto.CreateProductRequest;
import com.istad.pisey.e_commerce.dto.ProductResponse;
import com.istad.pisey.e_commerce.entity.Product;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring",
uses = {CategoryMapper.class}
)
public interface ProductMapper {

    ProductResponse toProductResponse(Product product);
    Product toEntity(CreateProductRequest createProductRequest);

}
