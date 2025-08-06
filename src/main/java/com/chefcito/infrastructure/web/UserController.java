package com.chefcito.infrastructure.web;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import com.chefcito.application.port.in.UserUseCases;
import com.chefcito.domain.model.User;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserUseCases userUseCases;

    @Autowired
    public UserController(UserUseCases userUseCases) {
        this.userUseCases = userUseCases;
    }

    @GetMapping
    public List<User> getAllUsers() {
        return userUseCases.getAllUsers();
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable String id) {
        return userUseCases.getUserById(id);
    }

    @PostMapping
    public void createUser(@RequestBody UserRequest request) {
        try {
            userUseCases.createUser(request.getName(), request.getEmail());
        } catch (com.chefcito.application.exception.ApplicationException ex) {
            throw new org.springframework.web.server.ResponseStatusException(org.springframework.http.HttpStatus.CONFLICT, ex.getMessage());
        } catch (com.chefcito.domain.exception.DomainException ex) {
            throw new org.springframework.web.server.ResponseStatusException(org.springframework.http.HttpStatus.BAD_REQUEST, ex.getMessage());
        }
    }

    public static class UserRequest {
        private String name;
        private String email;
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
    }
}
