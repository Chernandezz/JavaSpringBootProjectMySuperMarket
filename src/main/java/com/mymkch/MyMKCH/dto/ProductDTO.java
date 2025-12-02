package com.mymkch.MyMKCH.dto;


import lombok.Data;

@Data
public class ProductDTO {
    private String sku;
    private Integer quantity = 0;
    private String name;
    private String description;
    private Double price;
    private String category;
    private Boolean active = false;
}
