package com.example.demo.services;

import org.springframework.stereotype.Service;

import com.example.demo.entities.User;
import com.example.demo.repositories.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
  private final UserRepository repository;

  public User createUser(String name) {
    User user = User.builder().name(name).build();
    
    return repository.save(user);
  }

  public User getUser(Long id) {
    return repository.findById(id).orElseThrow();
  }
}
