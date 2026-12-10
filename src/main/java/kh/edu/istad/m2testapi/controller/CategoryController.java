package kh.edu.istad.m2testapi.controller;

import jakarta.validation.Valid;
import kh.edu.istad.m2testapi.dto.CategoryCreateRequest;
import kh.edu.istad.m2testapi.dto.CategoryResponse;
import kh.edu.istad.m2testapi.dto.CategoryUpdateRequest;
import kh.edu.istad.m2testapi.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping
    public List<CategoryResponse> getAllCategories(
            @RequestParam(required = false) String name,
            @RequestParam(required = false, defaultValue = "id") String sortBy,
            @RequestParam(required = false, defaultValue = "ASC") String direction
    ) {
        return categoryService.getAllCategories(name, sortBy, direction);
    }

    @GetMapping("/{id}")
    public CategoryResponse getCategoryById(@PathVariable Integer id) {
        return categoryService.getCategoryById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CategoryResponse createCategory(
            @Valid @RequestBody CategoryCreateRequest request
    ) {
        return categoryService.createCategory(request);
    }

    @PatchMapping("/{id}")
    public CategoryResponse updateCategoryById(
            @PathVariable Integer id,
            @Valid @RequestBody CategoryUpdateRequest request
    ) {
        return categoryService.updateCategoryById(id, request);
    }
}
