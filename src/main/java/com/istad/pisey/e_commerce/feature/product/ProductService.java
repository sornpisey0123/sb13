package com.istad.pisey.e_commerce.feature.product;

import com.istad.pisey.e_commerce.feature.product.dto.CreateProductRequest;
import com.istad.pisey.e_commerce.feature.product.dto.PatchProductRequest;
import com.istad.pisey.e_commerce.feature.product.dto.ProductResponse;
import org.springframework.data.domain.Page;

public interface ProductService {

    /**
     * Patch product by ID
     */
    ProductResponse patchById(Integer id, PatchProductRequest patchProductRequest);

    /**
     *  Find products by pagination
     */
    Page<ProductResponse> findAll(int pageNumber, int pageSize);

    /**
     * Create new product
     */
    public void createNew(CreateProductRequest productRequest);

    Page<ProductResponse> searchByName(String name, int pageNumber, int pageSize);

}
