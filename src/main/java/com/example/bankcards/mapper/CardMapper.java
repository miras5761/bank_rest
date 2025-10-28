package com.example.bankcards.mapper;

import com.example.bankcards.dto.CardCreateResponse;
import com.example.bankcards.dto.CardGetBalanceResponse;
import com.example.bankcards.dto.CardGetResponse;
import com.example.bankcards.dto.CardUpdateDto;
import com.example.bankcards.entity.Card;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CardMapper {

    @Mapping(target = "cardNumber", expression = "java(com.example.bankcards.util.CardMask.mask(card.getCardNumber()))")
    CardCreateResponse toResponse(Card card);

    @Mapping(target = "cardNumber", expression = "java(com.example.bankcards.util.CardMask.mask(card.getCardNumber()))")
    CardGetResponse toGetResponse(Card card);

    @Mapping(target = "cardNumber", expression = "java(com.example.bankcards.util.CardMask.mask(card.getCardNumber()))")
    CardUpdateDto toUpdateResponse(Card card);

    @Mapping(target = "cardNumber", expression = "java(com.example.bankcards.util.CardMask.mask(card.getCardNumber()))")
    CardGetBalanceResponse toGetBalanceResponse(Card card);
}
