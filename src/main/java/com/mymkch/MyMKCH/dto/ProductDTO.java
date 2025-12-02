package com.mymkch.MyMKCH.dto;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

public class ProductDTO {
    private String sku;
    private Integer quantity = 0;
    private String name;
    private String description;
    private Double price;
    private String category;
    private Boolean active = false;
}
