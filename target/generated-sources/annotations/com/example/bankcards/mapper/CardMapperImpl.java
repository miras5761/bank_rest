package com.example.bankcards.mapper;

import com.example.bankcards.dto.CardCreateResponse;
import com.example.bankcards.dto.CardGetBalanceResponse;
import com.example.bankcards.dto.CardGetResponse;
import com.example.bankcards.dto.CardUpdateDto;
import com.example.bankcards.entity.Card;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-29T01:27:21+0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.16 (Microsoft)"
)
@Component
public class CardMapperImpl implements CardMapper {

    @Override
    public CardCreateResponse toResponse(Card card) {
        if ( card == null ) {
            return null;
        }

        CardCreateResponse cardCreateResponse = new CardCreateResponse();

        cardCreateResponse.setOwner( card.getOwner() );
        cardCreateResponse.setValidityPeriod( card.getValidityPeriod() );
        cardCreateResponse.setCardStatus( card.getCardStatus() );

        cardCreateResponse.setCardNumber( com.example.bankcards.util.CardMask.mask(card.getCardNumber()) );

        return cardCreateResponse;
    }

    @Override
    public CardGetResponse toGetResponse(Card card) {
        if ( card == null ) {
            return null;
        }

        CardGetResponse cardGetResponse = new CardGetResponse();

        cardGetResponse.setOwner( card.getOwner() );
        cardGetResponse.setValidityPeriod( card.getValidityPeriod() );

        cardGetResponse.setCardNumber( com.example.bankcards.util.CardMask.mask(card.getCardNumber()) );

        return cardGetResponse;
    }

    @Override
    public CardUpdateDto toUpdateResponse(Card card) {
        if ( card == null ) {
            return null;
        }

        CardUpdateDto cardUpdateDto = new CardUpdateDto();

        cardUpdateDto.setOwner( card.getOwner() );
        cardUpdateDto.setCardStatus( card.getCardStatus() );

        cardUpdateDto.setCardNumber( com.example.bankcards.util.CardMask.mask(card.getCardNumber()) );

        return cardUpdateDto;
    }

    @Override
    public CardGetBalanceResponse toGetBalanceResponse(Card card) {
        if ( card == null ) {
            return null;
        }

        CardGetBalanceResponse cardGetBalanceResponse = new CardGetBalanceResponse();

        cardGetBalanceResponse.setOwner( card.getOwner() );
        cardGetBalanceResponse.setValidityPeriod( card.getValidityPeriod() );
        cardGetBalanceResponse.setCardStatus( card.getCardStatus() );
        cardGetBalanceResponse.setBalance( card.getBalance() );

        cardGetBalanceResponse.setCardNumber( com.example.bankcards.util.CardMask.mask(card.getCardNumber()) );

        return cardGetBalanceResponse;
    }
}
