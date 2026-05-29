package com.payflow.service;

import com.payflow.entity.User;
import com.payflow.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User registerUser(User user) {
        return userRepository.save(user);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    public User getUserByUpiId(String upiId) {
         /* At startup, Spring Data JPA scans UserRepository and reads the method
         name "findByUpiId". It parses "findBy" as a SELECT trigger and "UpiId"
         as the field to filter on, then auto-generates the query:
         SELECT * FROM users WHERE upi_id = ?
         The ? gets replaced at runtime with whatever upi value is passed in.
         No SQL or @Query annotation needed — Spring handles it all automatically. */
        return userRepository.findByUpiId(upiId);
    }

    public List<User> getUsersAboveBalance(Double balance) {
        return userRepository.usersAboveBalance(balance);
    }
}
