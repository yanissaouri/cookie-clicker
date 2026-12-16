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

    public User findById(Long id){
        return userRepository.findById(id).orElseThrow(
                () -> new RuntimeException("No users found with this id " + id));
    }

    public User createUser(User user){
        return userRepository.save(user);
    }

    public User updateUser(Long id, User user){
        User existingUser = userRepository.findById(id).orElseThrow(
                () -> new RuntimeException("No users found with this id xx " + id));
        existingUser.setPseudo(user.getPseudo());
        existingUser.setCookieCount(user.getCookieCount());
        existingUser.setCookieMax(user.getCookieMax());
        existingUser.setAutoClickUpgradeLevel(user.getAutoClickUpgradeLevel());
        existingUser.setClickMultiplierUpgradeLevel(user.getClickMultiplierUpgradeLevel());
        return userRepository.save(existingUser);
    }

    public User deleteUser(Long id){
        User existingUser = userRepository.findById(id).orElseThrow(
                () -> new RuntimeException("No users found with this id " + id));
        userRepository.delete(existingUser);
        return existingUser;
    }
}
