package com.istad.pisey.e_commerce.service;

import com.istad.pisey.e_commerce.dto.CreateProductRequest;
import com.istad.pisey.e_commerce.dto.PatchProductRequest;
import com.istad.pisey.e_commerce.dto.ProductResponse;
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

}
