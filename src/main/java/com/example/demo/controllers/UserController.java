package com.example.demo.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.CreateUserRequest;
import com.example.demo.dto.UserDto;
import com.example.demo.entities.User;
import com.example.demo.services.UserService;

@RestController
@RequestMapping("/users")
public class UserController {
  private final UserService userService;

  public UserController(UserService userService) {
    this.userService = userService;
  }

  @GetMapping()
  public User getUser(@RequestParam Long id) {
    return userService.getUser(id);
  }

  @GetMapping("/{id}")
  public String getUser2(@PathVariable Long id) {
    return "User id = " + id;
  }

  @GetMapping("/user")
  public UserDto getUser() {
    return new UserDto(1L, "Vlad");
  }

  @PostMapping()
  public User createUser(@RequestBody CreateUserRequest request) {
    return userService.createUser(request.getName());
  }

  @PostMapping("/status")
  public ResponseEntity<String> createUser() {
    return ResponseEntity.status(HttpStatus.CREATED).body("Created");
  }
}
