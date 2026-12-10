package kh.edu.istad.m2testapi.mapper;

import kh.edu.istad.m2testapi.dto.ProductCreateRequest;
import kh.edu.istad.m2testapi.dto.ProductResponse;
import kh.edu.istad.m2testapi.model.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "isAvailable", ignore = true)
    @Mapping(target = "category", ignore = true)
    Product mapProductCreateRequestToProduct(ProductCreateRequest request);

    @Mapping(source = "category.id", target = "categoryId")
    @Mapping(source = "category.name", target = "categoryName")
    ProductResponse mapProductToProductResponse(Product product);
}
