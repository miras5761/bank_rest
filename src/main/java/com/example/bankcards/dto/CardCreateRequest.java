package com.example.bankcards.dto;

import lombok.Data;

@Data
public class CardCreateRequest{

    private String cardNumber;
    private String owner;
    private Integer userId;
}
