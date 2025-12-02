package com.mymkch.MyMKCH.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class GiftCardDTO {
    private UUID id;
    private String cardNumber;
    private Double balance;
    private Boolean active;
    private LocalDateTime expirationDate;
}
