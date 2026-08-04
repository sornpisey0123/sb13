package com.istad.pisey.e_commerce.feature.product;

import com.istad.pisey.e_commerce.feature.product.dto.CreateProductRequest;
import com.istad.pisey.e_commerce.feature.product.dto.PatchProductRequest;
import com.istad.pisey.e_commerce.feature.product.dto.ProductResponse;
import com.istad.pisey.e_commerce.feature.category.Category;
import com.istad.pisey.e_commerce.feature.product.Product;
import com.istad.pisey.e_commerce.feature.tag.Tag;
import com.istad.pisey.e_commerce.feature.product.ProductMapper;
import com.istad.pisey.e_commerce.feature.category.CategoryRepository;
import com.istad.pisey.e_commerce.feature.product.ProductRepository;
import com.istad.pisey.e_commerce.feature.tag.TagRepository;
import com.istad.pisey.e_commerce.feature.product.ProductService;
import com.istad.pisey.e_commerce.utils.GenerateUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;


@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final TagRepository tagRepository;
    private  final ProductMapper productMapper;

    @Override
    public ProductResponse patchById(Integer id, PatchProductRequest patchProductRequest) {

        // Validate product id
        Product validProduct = productRepository.findById(id)
                .orElseThrow(()->new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Product has been not found"
                ));

        // Validate category ID if client patch


        return null;
    }

    @Override
    public Page<ProductResponse> findAll(int pageNumber, int pageSize) {
        Sort sortByIdDesc = Sort.by(Sort.Direction.DESC, "id");
        // To create pagination
        Pageable pageable = PageRequest.of(pageNumber, pageSize,sortByIdDesc);
        return productRepository.findAll(pageable)
                .map(productMapper::toProductResponse);
    }

    @Override
    public void createNew(CreateProductRequest createProductRequest) {
        // TODO
        // Validate category ID
        Category validCategory = categoryRepository
                .findById(createProductRequest.categoryId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Category has not been found"
                ));

        // Validate tag IDs
        List<Tag> validTags = createProductRequest.tagIds()
                .stream()
                .map(tagId -> tagRepository.findById(tagId)
                        .orElseThrow(() -> new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Tag ID = " + tagId + "has not been found"
                        )))
                .toList();

        Product newProduct = productMapper.toEntity(createProductRequest);
        newProduct.setCode(GenerateUtils.getProductCode()); // SB13-SKU-000001
        newProduct.setSlug(GenerateUtils.toSlug(newProduct.getName())); // ice-latte, angkor-beer
        newProduct.setCategory(validCategory);
        newProduct.setTags(validTags);
        newProduct.setIsDelete(false);
        productRepository.save(newProduct);
    }

    @Override
    public Page<ProductResponse> searchByName(String name, int pageNumber, int pageSize) {
        Sort sortByIdDesc = Sort.by(Sort.Direction.DESC, "id");
        Pageable pageable = PageRequest.of(pageNumber, pageSize, sortByIdDesc);
        return productRepository.findByNameContainingIgnoreCase(name, pageable)
                .map(productMapper::toProductResponse);
    }
}