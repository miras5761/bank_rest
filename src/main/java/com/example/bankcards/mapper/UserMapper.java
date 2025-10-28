package com.example.bankcards.mapper;

import com.example.bankcards.dto.CardGetResponse;
import com.example.bankcards.dto.UserGetResponse;
import com.example.bankcards.dto.UserUpdateRequest;
import com.example.bankcards.dto.UserUpdateResponse;
import com.example.bankcards.entity.Card;
import com.example.bankcards.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "cards", source = "cards")
    UserGetResponse toGetResponse(User user);

    @Mapping(target = "cardNumber", expression = "java(com.example.bankcards.util.CardMask.mask(card.getCardNumber()))")
    CardGetResponse toCardGetResponse(Card card);

    void updateUserFromRequest(UserUpdateRequest request, @MappingTarget User entity);

    UserUpdateResponse toUpdateResponse(User user);
}
