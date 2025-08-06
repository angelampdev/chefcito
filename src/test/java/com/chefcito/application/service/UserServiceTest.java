package com.chefcito.application.service;

import com.chefcito.domain.model.User;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class UserServiceTest {
    @Test
    void testCreateAndGetUser() {
        UserService service = new UserService();
        service.createUser("Alice", "alice@email.com");
        List<User> users = service.getAllUsers();
        assertEquals(1, users.size());
        assertEquals("Alice", users.get(0).getName());
        assertEquals("alice@email.com", users.get(0).getEmail());
    }

    @Test
    void testGetUserById() {
        UserService service = new UserService();
        service.createUser("Bob", "bob@email.com");
        User user = service.getAllUsers().get(0);
        User found = service.getUserById(user.getId());
        assertNotNull(found);
        assertEquals("Bob", found.getName());
    }
}
