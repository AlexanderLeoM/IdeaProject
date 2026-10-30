package ru.developer.spring.service;

import org.springframework.stereotype.Service;
import ru.developer.spring.model.User;
import ru.developer.spring.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;


    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public boolean register(String username, String email, String rawPassword) {
        if (userRepository.findByUsername(username) != null) {
            return false;
        }
        String encodedPassword = passwordEncoder.encode(rawPassword);
        User user = new User(null, username, encodedPassword, email, "USER");
        userRepository.save(user);
        return true;
    }

    public User authenticate(String username, String rawPassword) {
        User user = userRepository.findByUsername(username);
        if (user == null) {
            return null;
        }

        String storedPassword = user.getPassword();
        if (storedPassword == null) {
            return null;
        }
        boolean match = passwordEncoder.matches(rawPassword, storedPassword);

        if (!match) {
            return null;
        }
        return user;
    }
}
