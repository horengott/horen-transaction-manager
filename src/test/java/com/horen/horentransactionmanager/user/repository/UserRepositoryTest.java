package com.horen.horentransactionmanager.user.repository;

import com.horen.horentransactionmanager.user.entity.User;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void shouldSaveUser() {

        User user = new User("sukatest@gmail.com");

        User savedUser = userRepository.save(user);

        assertNotNull(savedUser.getId());

        assertEquals(
                "sukatest@gmail.com",
                savedUser.getEmail()
        );

        User fetchedUser = userRepository
                .findById(savedUser.getId())
                .orElseThrow();

        assertEquals(
                savedUser.getId(),
                fetchedUser.getId()
        );

        System.out.println("user id: " + savedUser.getId());
    }
}