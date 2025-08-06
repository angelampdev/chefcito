package com.chefcito.application.port.in;

import com.chefcito.domain.model.User;
import java.util.List;

public interface UserUseCases {
    List<User> getAllUsers();
    User getUserById(String id);
    void createUser(String name, String email);
}
