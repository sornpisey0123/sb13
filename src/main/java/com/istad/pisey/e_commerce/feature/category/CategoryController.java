package com.istad.pisey.e_commerce.feature.category;

import com.istad.pisey.e_commerce.feature.category.dto.CategoryResponse;
import com.istad.pisey.e_commerce.feature.category.dto.CreateCategoryRequest;
import com.istad.pisey.e_commerce.feature.category.dto.UpdateCategoryRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryRepository.CategoryService categoryService;

    @GetMapping("/{id}")
    public CategoryResponse findById( @PathVariable Integer id){
        return categoryService.findById(id);
    }


    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Integer id){
        categoryService.deleteById(id);
    }

    @PutMapping("/{id}")
    public CategoryResponse categoryResponse(@PathVariable Integer id,
                                             @Valid @RequestBody UpdateCategoryRequest updateCategoryRequest){

    return categoryService.updateById(id, updateCategoryRequest);
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public CategoryResponse createNew(@Valid @RequestBody CreateCategoryRequest createCategoryRequest) {
        return categoryService.createNew(createCategoryRequest);
    }

    @GetMapping
    public Page<CategoryResponse> findAll(
            @RequestParam(required = false, defaultValue = "0") int pageNumber,
            @RequestParam(required = false, defaultValue = "25") int pageSize
    ){
        Sort sortById = Sort.by(Sort.Direction.DESC, "id");
        Pageable pageable = PageRequest.of(pageNumber, pageSize, sortById);
        return categoryService.findAll(pageable);
    }

    @GetMapping("/search")
    public Page<CategoryResponse> searchByName(
            @RequestParam(required = false, defaultValue = "") String name,
            @RequestParam(required = false, defaultValue = "0") int pageNumber,
            @RequestParam(required = false, defaultValue = "25") int pageSize
    ) {
        Sort sortById = Sort.by(Sort.Direction.DESC, "id");
        Pageable pageable = PageRequest.of(pageNumber, pageSize, sortById);
        return categoryService.searchByName(name, pageable);
    }
}
