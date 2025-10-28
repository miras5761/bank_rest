package com.example.bankcards.controller;

import com.example.bankcards.dto.UserGetResponse;
import com.example.bankcards.dto.UserUpdateRequest;
import com.example.bankcards.dto.UserUpdateResponse;
import com.example.bankcards.exception.UserNotFoundException;
import com.example.bankcards.service.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserControllerTest {

    @Mock
    private UserService userService;

    @InjectMocks
    private UserController userController;

    @Test
    void testGetUser_Success() {
        UserGetResponse response = new UserGetResponse();
        response.setId(1);
        response.setFirstname("Miras");
        response.setLastname("Ospan");

        when(userService.getUser(1)).thenReturn(response);

        ResponseEntity<?> result = userController.getUser(1);

        assertEquals(HttpStatus.FOUND, result.getStatusCode());
        assertEquals(response, result.getBody());
        verify(userService, times(1)).getUser(1);
    }

    @Test
    void testGetUser_NotFound(){
        when(userService.getUser(1)).thenThrow(new UserNotFoundException("User not found"));

        ResponseEntity<?> result = userController.getUser(1);

        assertEquals(HttpStatus.NOT_FOUND, result.getStatusCode());
        assertEquals("User not found", result.getBody());
        verify(userService, times(1)).getUser(1);
    }

    @Test
    void testGetAllUsers_Success(){
        UserGetResponse user1 = new UserGetResponse();
        user1.setId(1);
        user1.setFirstname("Miras");

        UserGetResponse user2 = new UserGetResponse();
        user2.setId(2);
        user2.setFirstname("Alice");

        List<UserGetResponse> users = List.of(user1, user2);
        when(userService.getAllUsers()).thenReturn(users);

        ResponseEntity<?> result = userController.getAllUsers();

        assertEquals(HttpStatus.FOUND, result.getStatusCode());
        assertEquals(users, result.getBody());
        verify(userService, times(1)).getAllUsers();
    }

    @Test
    void testUpdateUser_Success(){
        UserUpdateRequest request = new UserUpdateRequest();
        request.setFirstname("NewName");
        request.setLastname("NewLastName");

        UserUpdateResponse response = new UserUpdateResponse();
        response.setFirstname("NewName");
        response.setLastname("NewLastName");

        when(userService.updateUser(1, request)).thenReturn(response);

        ResponseEntity<?> result = userController.updateUser(1, request);

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(response, result.getBody());
        verify(userService, times(1)).updateUser(1, request);
    }

    @Test
    void testUpdateUser_Exception(){
        UserUpdateRequest request = new UserUpdateRequest();
        request.setFirstname("Error");

        when(userService.updateUser(1, request)).thenThrow(new RuntimeException("Something went wrong"));

        ResponseEntity<?> result = userController.updateUser(1, request);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, result.getStatusCode());
        assertEquals("Something went wrong", result.getBody());
        verify(userService, times(1)).updateUser(1, request);
    }
}
