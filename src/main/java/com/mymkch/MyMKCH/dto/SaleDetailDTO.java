package com.mymkch.MyMKCH.dto;

import com.mymkch.MyMKCH.model.Product;
import com.mymkch.MyMKCH.model.Sale;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

import java.util.UUID;

public class SaleDetailDTO {
    private UUID id;
    private String name;
    private Integer quantity;
    private Double price;
    private Double total;
}
