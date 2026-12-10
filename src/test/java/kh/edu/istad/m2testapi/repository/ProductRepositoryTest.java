package kh.edu.istad.m2testapi.repository;


import kh.edu.istad.m2testapi.model.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class ProductRepositoryTest {

    @Autowired
    private ProductRepository productRepository;

    @Test // This is a unit test for the findAvailableProducts
    void testFindAvailableProducts() {
        List<Product> products = productRepository.findAvailableProducts(
                true,
                10
        );

        products.forEach(product -> {
            IO.println("Product found: " + product.getId() + " - " + product.getName());
        });
    }

}