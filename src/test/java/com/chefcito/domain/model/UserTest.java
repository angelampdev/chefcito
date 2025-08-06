package com.chefcito.domain.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UserTest {
    @Test
    void testUserCreation() {
        User user = new User("id1", "Alice", "alice@email.com");
        assertEquals("id1", user.getId());
        assertEquals("Alice", user.getName());
        assertEquals("alice@email.com", user.getEmail());
    }

    @Test
    void testSettersAndGetters() {
        User user = new User("id1", "Alice", "alice@email.com");
        user.setName("Bob");
        user.setEmail("bob@email.com");
        assertEquals("Bob", user.getName());
        assertEquals("bob@email.com", user.getEmail());
    }
}
