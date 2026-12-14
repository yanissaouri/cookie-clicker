package com.cookieClicker.backend.service;

import com.cookieClicker.backend.model.User;
import com.cookieClicker.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public Iterable<User> getAllUser(){
        return userRepository.findAll();
    }

    public User findById(long id){
        return userRepository.findById(id).orElseThrow(
                () -> new RuntimeException("No adventurer found with this id " + id));
    }

    public User createUser(User user){
        return userRepository.save(user);
    }
}
