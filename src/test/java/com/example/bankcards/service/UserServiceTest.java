package com.example.bankcards.service;

import com.example.bankcards.dto.UserGetResponse;
import com.example.bankcards.dto.UserUpdateRequest;
import com.example.bankcards.dto.UserUpdateResponse;
import com.example.bankcards.entity.User;
import com.example.bankcards.exception.UserNotFoundException;
import com.example.bankcards.mapper.UserMapper;
import com.example.bankcards.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private UserMapper userMapper;

    @InjectMocks
    private UserService userService;

    @Test
    void getUser_Success() {
        User user = new User();
        user.setId(1);
        UserGetResponse response = new UserGetResponse();

        when(userRepository.findById(1)).thenReturn(Optional.of(user));
        when(userMapper.toGetResponse(user)).thenReturn(response);

        UserGetResponse result = userService.getUser(1);

        assertEquals(response, result);
    }

    @Test
    void getUser_NotFound() {
        when(userRepository.findById(1)).thenReturn(Optional.empty());
        assertThrows(UserNotFoundException.class, () -> userService.getUser(1));
    }

    @Test
    void getAllUsers_Success() {
        User user1 = new User();
        User user2 = new User();
        UserGetResponse response1 = new UserGetResponse();
        UserGetResponse response2 = new UserGetResponse();

        when(userRepository.findAll()).thenReturn(List.of(user1, user2));
        when(userMapper.toGetResponse(user1)).thenReturn(response1);
        when(userMapper.toGetResponse(user2)).thenReturn(response2);

        List<UserGetResponse> result = userService.getAllUsers();

        assertEquals(2, result.size());
        assertTrue(result.contains(response1));
        assertTrue(result.contains(response2));
    }

    @Test
    void updateUser_Success() {
        UserUpdateRequest request = new UserUpdateRequest();
        User user = new User();
        UserUpdateResponse response = new UserUpdateResponse();

        when(userRepository.findById(1)).thenReturn(Optional.of(user));
        doNothing().when(userMapper).updateUserFromRequest(request, user);
        when(userMapper.toUpdateResponse(user)).thenReturn(response);

        UserUpdateResponse result = userService.updateUser(1, request);

        assertEquals(response, result);
        verify(userRepository).save(user);
    }

    @Test
    void updateUser_NotFound() {
        UserUpdateRequest request = new UserUpdateRequest();
        when(userRepository.findById(1)).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> userService.updateUser(1, request));
    }
}
