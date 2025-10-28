package com.example.bankcards.mapper;

import com.example.bankcards.dto.CardGetResponse;
import com.example.bankcards.dto.UserGetResponse;
import com.example.bankcards.dto.UserUpdateRequest;
import com.example.bankcards.dto.UserUpdateResponse;
import com.example.bankcards.entity.Card;
import com.example.bankcards.entity.User;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-29T01:27:21+0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.16 (Microsoft)"
)
@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public UserGetResponse toGetResponse(User user) {
        if ( user == null ) {
            return null;
        }

        UserGetResponse userGetResponse = new UserGetResponse();

        userGetResponse.setCards( cardListToCardGetResponseList( user.getCards() ) );
        userGetResponse.setId( user.getId() );
        userGetResponse.setFirstname( user.getFirstname() );
        userGetResponse.setLastname( user.getLastname() );
        userGetResponse.setEmail( user.getEmail() );
        userGetResponse.setRole( user.getRole() );

        return userGetResponse;
    }

    @Override
    public CardGetResponse toCardGetResponse(Card card) {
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
    public void updateUserFromRequest(UserUpdateRequest request, User entity) {
        if ( request == null ) {
            return;
        }

        entity.setFirstname( request.getFirstname() );
        entity.setLastname( request.getLastname() );
    }

    @Override
    public UserUpdateResponse toUpdateResponse(User user) {
        if ( user == null ) {
            return null;
        }

        UserUpdateResponse userUpdateResponse = new UserUpdateResponse();

        userUpdateResponse.setFirstname( user.getFirstname() );
        userUpdateResponse.setLastname( user.getLastname() );
        userUpdateResponse.setEmail( user.getEmail() );
        userUpdateResponse.setRole( user.getRole() );

        return userUpdateResponse;
    }

    protected List<CardGetResponse> cardListToCardGetResponseList(List<Card> list) {
        if ( list == null ) {
            return null;
        }

        List<CardGetResponse> list1 = new ArrayList<CardGetResponse>( list.size() );
        for ( Card card : list ) {
            list1.add( toCardGetResponse( card ) );
        }

        return list1;
    }
}
