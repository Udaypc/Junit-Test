package com.UnitTest.UnitTest;

import com.UnitTest.UnitTest.entity.User;
import com.UnitTest.UnitTest.repository.UserRepository;
import com.UnitTest.UnitTest.service.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;


    @Test
    public void testGetUser_Found(){
        User user=new User();
        user.setName("Amit");
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        String userName = userService.getUser(1);
        assertEquals("Amit", userName);
        verify(userRepository,times(1)).findById(1L);
    }

    @Test
    public void testGetUser_NotFound(){
        String expectedValue= "Not Found";

        when(userRepository.findById(1L)).thenReturn(Optional.empty());

        String response = userService.getUser(1L);
        assertEquals(expectedValue,response);
        verify(userRepository,times(1)).findById(1L);
    }


    @Test
    public void testCreateUser(){
        User user=new User();
        user.setName("Uday");
        when(userRepository.save(any(User.class))).thenReturn(user);

        User user1 = userService.createUser(user);
        assertEquals(user.getName(),user1.getName());
        verify(userRepository,times(1)).save(user);
    }

    @Test
    public void testUpdateUser_Found(){
        User user = new User();
        user.setName("User");

        when(userRepository.save(any(User.class))).thenReturn(user);
        when((userRepository.findById(1L))).thenReturn(Optional.of(user));
        Optional<User> user1 = userService.updateUser(1L, user);


        assertEquals(user.getId(),user1.get().getId());
        assertEquals(user.getName(),user1.get().getName());

        verify(userRepository,times(1)).findById(1L);
        verify(userRepository,times(1)).save(user);

    }

    @Test
    public void testUpdateUser_NotFound(){
        User user = new User();
        user.setName("Uday");

        when(userRepository.findById(1L)).thenReturn(Optional.empty());

        Optional<User> user1 = userService.updateUser(1L, user);
        assertFalse(user1.isPresent());
        verify(userRepository,times(1)).findById(1L);
    }

    @Test
    public void testDeleteUser_Found(){
        User user=new User();
        user.setName("Uday");

        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        boolean b = userService.deleteUser(1L);

        assertTrue(b);
        verify(userRepository,times(1)).findById(1L);
        verify(userRepository,times(1)).deleteById(1L);
    }

    @Test
    public void testDeleteUser_NotFound(){
        when(userRepository.findById(1L)).thenReturn(Optional.empty());

        boolean b = userService.deleteUser(1L);
        assertFalse(b);
        verify(userRepository,times(1)).findById(1L);
    }

    @Test
    public void testGetAllUser(){
        User user_1=new User();
        user_1.setName("Uday");
        User user_2=new User();
        user_2.setName("Ankit");
        List<User> users= Arrays.asList(user_1,user_2);

        when(userRepository.findAll()).thenReturn(users);

        List<User> all = userRepository.findAll();
        assertEquals(users.size(),all.size());
        verify(userRepository,times(1)).findAll();
    }



}
