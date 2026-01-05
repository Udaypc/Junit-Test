package com.UnitTest.UnitTest;

import com.UnitTest.UnitTest.controller.UserController;
import com.UnitTest.UnitTest.entity.User;
import com.UnitTest.UnitTest.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;

import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(UserController.class)
public class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UserService userService;

    @Test
    public void testUserNameFound() throws Exception {
        when(userService.getUser(1L)).thenReturn("Alice");
        mockMvc.perform(get("/user/1"))
                .andExpect(status().isOk())
                .andExpect(content().string("Alice"));
    }


    @Test
    public void testUserNameNotFound() throws Exception{
        when(userService.getUser(1L)).thenReturn("Not Found");
        mockMvc.perform(get("/user/1"))
                .andExpect(status().isNotFound())
                .andExpect(content().string("Not Found"));
    }

    @Test
    public void testCreateUser_200() throws Exception {
        User user = new User();
        user.setId(2);
        user.setName("Amit");
        when(userService.createUser(any(User.class))).thenReturn(user);

        mockMvc.perform(post("/user")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"id\":10,\"name\":\"Bob\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(2))
                .andExpect(jsonPath("$.name").value("Amit"));
    }

    @Test
    public void testUpdateUser_200() throws Exception {
        User user = new User();
        user.setId(1L);
        user.setName("Amit");
        when(userService.updateUser(eq(1L),any(User.class))).thenReturn(Optional.of(user));

        mockMvc.perform(put("/user/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"id\":10,\"name\":\"Bob\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Amit"));

    }

    @Test
    public void testUpdateUser_404() throws Exception {

        when(userService.updateUser(eq(1l),any(User.class))).thenReturn(Optional.empty());

        mockMvc.perform(put("/user/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"id\":10,\"name\":\"Bob\"}"))
                .andExpect(status().isNotFound());

    }

    @Test
    public void testDeleteUser_200() throws Exception {
        when(userService.deleteUser(1l)).thenReturn(true);

        mockMvc.perform(delete("/user/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    public void testDeleteUser_404() throws Exception {
        when(userService.deleteUser(1l)).thenReturn(false);

        mockMvc.perform(delete("/user/1"))
                .andExpect(status().isNotFound());
    }

    @Test
    public void testGetAllUsers_200() throws Exception{
        User user = new User();
        user.setName("Amit");
        User user1=new User();
        user1.setName("Rahul");

        List<User> users=new ArrayList<>();
        users.add(user1);
        users.add(user);
        when(userService.findAllUsers()).thenReturn(users);


        mockMvc.perform(get("/user/getAllUser"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Rahul"))
                .andExpect(jsonPath("$[1].name").value("Amit"));
    }


    @Test
    public void testGetAllUsers_204() throws Exception {
        when(userService.findAllUsers()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/user/getAllUser"))
                .andExpect(status().isNoContent());
    }

}
