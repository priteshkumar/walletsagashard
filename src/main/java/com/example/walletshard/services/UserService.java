package com.example.walletshard.services;

import com.example.walletshard.entities.User;
import com.example.walletshard.repositories.UserRepository;
import groovy.util.logging.Slf4j;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
  private final UserRepository userRepository;

  public User createUser(User user) {
    User newUser = this.userRepository.save(user);
    System.out.println(newUser.getId());
    System.out.println("created user in shardwallet" + (newUser.getId() % 2 + 1));
    return newUser;
  }

  public User getUserById(Long id) {
    return this.userRepository
        .findById(id)
        .orElseThrow(() -> new RuntimeException("user not found"));
  }

  public List<User> getUsersByName(String name) {
    return this.userRepository.findByNameContainingIgnoreCase(name);
  }
}
