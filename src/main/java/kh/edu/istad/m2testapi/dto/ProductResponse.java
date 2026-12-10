package kh.edu.istad.m2testapi.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class ProductResponse {

    private Integer id;
    private String name;
    private String description;
    private BigDecimal price;
    private Integer quantity;
    private Boolean isAvailable;
    private Integer categoryId;
    private String categoryName;
}
