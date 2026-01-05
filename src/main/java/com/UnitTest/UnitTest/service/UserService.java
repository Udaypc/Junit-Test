package com.UnitTest.UnitTest.service;

import com.UnitTest.UnitTest.entity.User;
import com.UnitTest.UnitTest.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public String getUser(long id){
        Optional<User> byId = userRepository.findById(id);
        if(byId.isPresent()){
            return byId.get().getName();
        }else{
            return "Not Found";
        }
    }


    public User createUser(User user){
        return userRepository.save(user);
    }

    public Optional<User> updateUser(long id, User user) {
        return userRepository.findById(id).map(existing -> userRepository.save(user));
    }

    public boolean deleteUser(long id) {
        if (userRepository.findById(id).isPresent()) {
            userRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public List<User> findAllUsers() {
        return userRepository.findAll();
    }
}
