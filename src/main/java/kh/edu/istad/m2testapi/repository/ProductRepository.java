package kh.edu.istad.m2testapi.repository;

import kh.edu.istad.m2testapi.model.Product;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    @Query("""
        SELECT p
        FROM Product AS p
        WHERE p.isAvailable = :isAvailable AND p.quantity > :quantity
    """)
    List<Product> findAvailableProducts(Boolean isAvailable, Integer quantity);

    List<Product> findByCategory_Id(Integer categoryId, Sort sort);

    List<Product> findByIsAvailable(Boolean isAvailable, Sort sort);

    List<Product> findByCategory_IdAndIsAvailable(Integer categoryId, Boolean isAvailable, Sort sort);
}
