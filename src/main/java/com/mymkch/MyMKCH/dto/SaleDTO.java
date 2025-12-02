package com.mymkch.MyMKCH.dto;


import lombok.Data;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
@Data
public class SaleDTO {
    private UUID id;
    private UUID clientId;
    private Double subTotal;
    private Double taxes;
    private Double discount;
    private Double total;
    private LocalDateTime createdAt;
    private List<SaleDetailDTO> detail = new ArrayList<>();
}
