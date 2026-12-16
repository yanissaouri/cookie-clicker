package com.cookieClicker.backend.controller;


import com.cookieClicker.backend.model.User;
import com.cookieClicker.backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService){
        this.userService = userService;
    }

    @GetMapping("/api/users")
    public Iterable<User> getUsers(){
        return userService.getAllUser();
    }

    @GetMapping("/api/users/{id}")
    public ResponseEntity<User> getAdventurerById(@PathVariable Long id){
        User user = userService.findById(id);
        if(user != null){
            return ResponseEntity.ok(user);
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping("/api/users")
    public ResponseEntity<User> createUser(@RequestBody User user){
        User savedUser = userService.createUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
    }

    @PutMapping("/api/users/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id,
                                           @RequestBody User user){
        User updatedUser = userService.updateUser(id, user);
        return ResponseEntity.status(HttpStatus.OK).body(updatedUser);
    }

    @DeleteMapping("api/users/{id}")
    public ResponseEntity<User> deleteUser(@PathVariable Long id){
        User deletedUser = userService.deleteUser(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(deletedUser);
    }
}
