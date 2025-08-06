package com.chefcito.application.service;

import com.chefcito.application.port.in.UserUseCases;
import com.chefcito.domain.model.User;
import java.util.List;
import java.util.ArrayList;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class UserService implements UserUseCases {
    private final List<User> users = new ArrayList<>();

    @Override
    public List<User> getAllUsers() {
        return users;
    }

    @Override
    public User getUserById(String id) {
        return users.stream()
            .filter(u -> u.getId().equals(id))
            .findFirst()
            .orElse(null);
    }

    @Override
    public void createUser(String name, String email) {
        for (User u : users) {
            if (u.getEmail().equals(email)) {
                throw new com.chefcito.application.exception.ApplicationException("El usuario ya existe con ese email");
            }
        }
        User user = new User(UUID.randomUUID().toString(), name, email);
        users.add(user);
    }
}
