package com.mymkch.MyMKCH.dto;


import lombok.Data;

import java.util.UUID;
@Data
public class SaleDetailDTO {
    private UUID id;
    private String name;
    private Integer quantity;
    private Double price;
    private Double total;
}
