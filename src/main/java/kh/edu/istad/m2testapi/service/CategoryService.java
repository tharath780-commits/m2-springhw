package kh.edu.istad.m2testapi.service;

import kh.edu.istad.m2testapi.dto.CategoryCreateRequest;
import kh.edu.istad.m2testapi.dto.CategoryResponse;
import kh.edu.istad.m2testapi.dto.CategoryUpdateRequest;

import java.util.List;

public interface CategoryService {

    List<CategoryResponse> getAllCategories(String name, String sortBy, String direction);

    CategoryResponse getCategoryById(Integer id);

    CategoryResponse createCategory(CategoryCreateRequest request);

    CategoryResponse updateCategoryById(Integer id, CategoryUpdateRequest request);
}
