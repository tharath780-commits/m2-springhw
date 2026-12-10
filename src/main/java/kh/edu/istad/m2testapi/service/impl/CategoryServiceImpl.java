package kh.edu.istad.m2testapi.service.impl;

import kh.edu.istad.m2testapi.dto.CategoryCreateRequest;
import kh.edu.istad.m2testapi.dto.CategoryResponse;
import kh.edu.istad.m2testapi.dto.CategoryUpdateRequest;
import kh.edu.istad.m2testapi.mapper.CategoryMapper;
import kh.edu.istad.m2testapi.model.Category;
import kh.edu.istad.m2testapi.repository.CategoryRepository;
import kh.edu.istad.m2testapi.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private static final Set<String> ALLOWED_SORT_FIELDS = Set.of("id", "name", "icon");

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @Override
    public List<CategoryResponse> getAllCategories(String name, String sortBy, String direction) {
        Sort sort = buildSort(sortBy, direction);

        List<Category> categories = (name == null || name.isBlank())
                ? categoryRepository.findAll(sort)
                : categoryRepository.filterCategories(name, sort);

        return categories.stream()
                .map(categoryMapper::mapCategoryToCategoryResponse)
                .toList();
    }

    @Override
    public CategoryResponse getCategoryById(Integer id) {
        return categoryRepository.findById(id)
                .map(categoryMapper::mapCategoryToCategoryResponse)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Category not found"
                ));
    }

    @Override
    public CategoryResponse createCategory(CategoryCreateRequest request) {
        if (categoryRepository.existsByNameIgnoreCase(request.name())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Category already exists"
            );
        }

        Category category = categoryMapper.mapCategoryCreateRequestToCategory(request);
        Category savedCategory = categoryRepository.save(category);

        return categoryMapper.mapCategoryToCategoryResponse(savedCategory);
    }

    @Override
    public CategoryResponse updateCategoryById(Integer id, CategoryUpdateRequest request) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Category not found"
                ));

        if (request.name() != null && !request.name().isBlank()) {
            if (categoryRepository.existsByNameIgnoreCaseAndIdNot(request.name(), id)) {
                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "Category already exists"
                );
            }
            category.setName(request.name());
        }

        if (request.icon() != null && !request.icon().isBlank()) {
            category.setIcon(request.icon());
        }

        Category updatedCategory = categoryRepository.save(category);

        return categoryMapper.mapCategoryToCategoryResponse(updatedCategory);
    }

    private Sort buildSort(String sortBy, String direction) {
        String field = (sortBy == null || sortBy.isBlank()) ? "id" : sortBy;

        if (!ALLOWED_SORT_FIELDS.contains(field)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid sort field: " + field
            );
        }

        String directionValue = (direction == null || direction.isBlank()) ? "ASC" : direction;

        try {
            return Sort.by(Sort.Direction.fromString(directionValue), field);
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid sort direction: " + directionValue
            );
        }
    }
}
