package com.example.walletshard.controllers;

import com.example.walletshard.entities.User;
import com.example.walletshard.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {
  private final UserService userService;

  @PostMapping
  public ResponseEntity<User> createUser(@RequestBody User user) {
    User newUser = this.userService.createUser(user);
    return ResponseEntity.status(HttpStatus.CREATED).body(newUser);
  }

  @GetMapping("/{id}")
  public ResponseEntity<User> getUserById(@PathVariable Long id) {
    User user = this.userService.getUserById(id);
    return ResponseEntity.ok(user);
  }

  @GetMapping("/name")
  public ResponseEntity<List<User>> getUsersByName(@RequestParam String name) {
    List<User> users = this.userService.getUsersByName(name);
    return ResponseEntity.ok(users);
  }
}
