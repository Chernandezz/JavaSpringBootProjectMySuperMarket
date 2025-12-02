package com.mymkch.MyMKCH.dto;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

public class GifcardDTO {
    private UUID id;
    private String cardNumber;
    private Double balance;
    private Boolean active;
    private LocalDateTime expirationDate;
}
