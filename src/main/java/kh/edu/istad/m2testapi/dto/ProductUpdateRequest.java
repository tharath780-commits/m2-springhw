package kh.edu.istad.m2testapi.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record ProductUpdateRequest(

        @Size(min = 3, max = 50, message = "Product name must be between 3 and 50 characters")
        String name,

        String description,

        @DecimalMin(value = "0.01", message = "Price must be greater than 0")
        BigDecimal price,

        @PositiveOrZero(message = "Quantity must not be negative")
        Integer quantity,

        Boolean isAvailable,

        Integer categoryId

) {
}
