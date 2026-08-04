package com.istad.pisey.e_commerce.feature.product;


import com.istad.pisey.e_commerce.feature.product.dto.CreateProductRequest;
import com.istad.pisey.e_commerce.feature.product.dto.PatchProductRequest;
import com.istad.pisey.e_commerce.feature.product.dto.ProductResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor

public class ProductController {

    private final ProductService productService;


    @PatchMapping("/{id}")
    public ProductResponse patchById(
            @PathVariable Integer id,
            @Valid @RequestBody PatchProductRequest patchProductRequest){

        return null;
    }

    @GetMapping
    public Page<ProductResponse> findAll(
        @RequestParam(required = false, defaultValue = "0") Integer pageNumber,
        @RequestParam(required = false, defaultValue = "25") Integer pageSize
    ){
        return productService.findAll(pageNumber,pageSize);
    }


    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public void createNew(@Valid @RequestBody CreateProductRequest createProductRequest) {
        productService.createNew(createProductRequest);
    }

    @GetMapping("/search")
    public Page<ProductResponse> searchByName(
            @RequestParam(required = false, defaultValue = "") String name,
            @RequestParam(required = false, defaultValue = "0") Integer pageNumber,
            @RequestParam(required = false, defaultValue = "25") Integer pageSize
    ) {
        return productService.searchByName(name, pageNumber, pageSize);
    }

}
