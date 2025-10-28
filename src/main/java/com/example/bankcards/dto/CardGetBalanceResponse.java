package com.example.bankcards.dto;

import com.example.bankcards.entity.CardStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CardGetBalanceResponse {

    private String cardNumber;
    private String owner;
    private Date validityPeriod;
    private CardStatus cardStatus;
    private double balance;
}
