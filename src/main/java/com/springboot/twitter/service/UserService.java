package com.springboot.twitter.service;

import com.springboot.twitter.repository.User;
import com.springboot.twitter.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<User> getUsers() {
        return userRepository.findAll();
    }

    public User addUser(User user) {
        Optional<User> signedInAlready = userRepository.findByEmail(user.getEmail());
        if (signedInAlready.isPresent()) {
            throw new IllegalStateException("User already exists");
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    public void deleteUser(Long userId) {
        Optional<User> user = userRepository.findById(userId);
        if (user.isEmpty()) {
            throw new IllegalStateException("User not found");
        }
        userRepository.deleteById(userId);
    }

    public void updateUser(Long userId, String email, String fullName) {
        Optional<User> optionalUser = userRepository.findById(userId);
        if (optionalUser.isEmpty()) {
            throw new IllegalStateException("User not found");
        }

        User user = optionalUser.get();

        if (email != null && !email.equals(user.getEmail())) {
            Optional<User> signedInAlready = userRepository.findByEmail(email);
            if (signedInAlready.isPresent()) {
                throw new IllegalStateException("User already exists");
            }
            user.setEmail(email);
        }

        if (fullName != null && !fullName.equals(user.getFullName())) {
            user.setFullName(fullName);
        }

        userRepository.save(user);
    }
}
