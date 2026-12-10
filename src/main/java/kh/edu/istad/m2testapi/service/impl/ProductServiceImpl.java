package kh.edu.istad.m2testapi.service.impl;

import kh.edu.istad.m2testapi.dto.ProductCreateRequest;
import kh.edu.istad.m2testapi.dto.ProductResponse;
import kh.edu.istad.m2testapi.dto.ProductUpdateRequest;
import kh.edu.istad.m2testapi.mapper.ProductMapper;
import kh.edu.istad.m2testapi.model.Category;
import kh.edu.istad.m2testapi.model.Product;
import kh.edu.istad.m2testapi.repository.CategoryRepository;
import kh.edu.istad.m2testapi.repository.ProductRepository;
import kh.edu.istad.m2testapi.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private static final Set<String> ALLOWED_SORT_FIELDS = Set.of("id", "name", "price", "quantity");

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductMapper productMapper;

    @Override
    public List<ProductResponse> getAllProducts(
            Integer categoryId,
            Boolean isAvailable,
            String sortBy,
            String direction
    ) {
        Sort sort = buildSort(sortBy, direction);

        List<Product> products;
        if (categoryId != null && isAvailable != null) {
            products = productRepository.findByCategory_IdAndIsAvailable(categoryId, isAvailable, sort);
        } else if (categoryId != null) {
            products = productRepository.findByCategory_Id(categoryId, sort);
        } else if (isAvailable != null) {
            products = productRepository.findByIsAvailable(isAvailable, sort);
        } else {
            products = productRepository.findAll(sort);
        }

        return products.stream()
                .map(productMapper::mapProductToProductResponse)
                .toList();
    }

    @Override
    public ProductResponse getProductById(Integer id) {
        return productRepository.findById(id)
                .map(productMapper::mapProductToProductResponse)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Product not found"
                ));
    }

    @Override
    public ProductResponse createProduct(ProductCreateRequest request) {
        Category category = findCategory(request.categoryId());

        Product product = productMapper.mapProductCreateRequestToProduct(request);
        product.setCategory(category);
        product.setIsAvailable(request.quantity() > 0);

        Product savedProduct = productRepository.save(product);

        return productMapper.mapProductToProductResponse(savedProduct);
    }

    @Override
    public ProductResponse updateProductById(Integer id, ProductUpdateRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Product not found"
                ));

        if (request.name() != null && !request.name().isBlank()) {
            product.setName(request.name());
        }

        if (request.description() != null && !request.description().isBlank()) {
            product.setDescription(request.description());
        }

        if (request.price() != null) {
            product.setPrice(request.price());
        }

        if (request.quantity() != null) {
            product.setQuantity(request.quantity());
            if (request.isAvailable() == null) {
                product.setIsAvailable(request.quantity() > 0);
            }
        }

        if (request.isAvailable() != null) {
            product.setIsAvailable(request.isAvailable());
        }

        if (request.categoryId() != null) {
            product.setCategory(findCategory(request.categoryId()));
        }

        Product updatedProduct = productRepository.save(product);

        return productMapper.mapProductToProductResponse(updatedProduct);
    }

    private Category findCategory(Integer categoryId) {
        return categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Category not found"
                ));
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
