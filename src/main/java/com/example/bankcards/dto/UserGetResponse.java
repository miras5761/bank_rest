package com.example.bankcards.dto;

import com.example.bankcards.entity.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserGetResponse {

    private Integer id;
    private String firstname;
    private String lastname;
    private String email;
    private Role role;
    private List<CardGetResponse> cards;
}
