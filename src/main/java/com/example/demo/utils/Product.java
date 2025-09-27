package com.example.demo.utils;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Product {

    private UUID productId;
    private String name;
    private UUID categoryId;
    private Integer quantity;
    private Double price;
    private String description;
    private String image;


}
