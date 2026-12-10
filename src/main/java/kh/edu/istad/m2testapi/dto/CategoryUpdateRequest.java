package kh.edu.istad.m2testapi.dto;

import jakarta.validation.constraints.Size;

public record CategoryUpdateRequest(

        @Size(min = 2, max = 50, message = "Category name must be between 2 and 50 characters")
        String name,

        @Size(max = 255, message = "Icon must not exceed 255 characters")
        String icon

) {
}
