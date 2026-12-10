package kh.edu.istad.m2testapi.mapper;

import kh.edu.istad.m2testapi.dto.CategoryCreateRequest;
import kh.edu.istad.m2testapi.dto.CategoryResponse;
import kh.edu.istad.m2testapi.model.Category;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "products", ignore = true)
    Category mapCategoryCreateRequestToCategory(CategoryCreateRequest request);

    CategoryResponse mapCategoryToCategoryResponse(Category category);
}
