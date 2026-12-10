package kh.edu.istad.m2testapi.service;

import kh.edu.istad.m2testapi.dto.ProductCreateRequest;
import kh.edu.istad.m2testapi.dto.ProductResponse;
import kh.edu.istad.m2testapi.dto.ProductUpdateRequest;

import java.util.List;

public interface ProductService {

    List<ProductResponse> getAllProducts(
            Integer categoryId,
            Boolean isAvailable,
            String sortBy,
            String direction
    );

    ProductResponse getProductById(Integer id);

    ProductResponse createProduct(ProductCreateRequest request);

    ProductResponse updateProductById(Integer id, ProductUpdateRequest request);
}
