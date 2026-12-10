package kh.edu.istad.m2testapi.controller;

import jakarta.validation.Valid;
import kh.edu.istad.m2testapi.dto.ProductCreateRequest;
import kh.edu.istad.m2testapi.dto.ProductResponse;
import kh.edu.istad.m2testapi.dto.ProductUpdateRequest;
import kh.edu.istad.m2testapi.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public List<ProductResponse> getAllProducts(
            @RequestParam(required = false) Integer categoryId,
            @RequestParam(required = false) Boolean isAvailable,
            @RequestParam(required = false, defaultValue = "id") String sortBy,
            @RequestParam(required = false, defaultValue = "ASC") String direction
    ) {
        return productService.getAllProducts(categoryId, isAvailable, sortBy, direction);
    }

    @GetMapping("/{id}")
    public ProductResponse getProductById(@PathVariable Integer id) {
        return productService.getProductById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponse createProduct(
            @Valid @RequestBody ProductCreateRequest request
    ) {
        return productService.createProduct(request);
    }

    @PatchMapping("/{id}")
    public ProductResponse updateProductById(
            @PathVariable Integer id,
            @Valid @RequestBody ProductUpdateRequest request
    ) {
        return productService.updateProductById(id, request);
    }
}
