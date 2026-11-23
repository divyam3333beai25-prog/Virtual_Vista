package virtualvista.service;

import virtualvista.model.User;
import virtualvista.repository.UserRepository;
import virtualvista.util.InputValidator;

import java.util.List;
import java.util.UUID;

/**
 * Service class handling User account business logic.
 * Demonstrates: Business logic, Input validation delegation, and repository interaction.
 */
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public boolean registerUser(String username, String password, String email) {
        if (!InputValidator.isValidUsername(username)) {
            System.out.println("[Error] Username must be alphanumeric and at least 3 characters long.");
            return false;
        }
        if (!InputValidator.isValidPassword(password)) {
            System.out.println("[Error] Password must be at least 4 characters long.");
            return false;
        }
        if (!InputValidator.isValidEmail(email)) {
            System.out.println("[Error] Please enter a valid email address (e.g., name@domain.com).");
            return false;
        }
        if (userRepository.exists(username)) {
            System.out.println("[Error] Username '" + username + "' is already registered. Please choose another.");
            return false;
        }

        String newId = "U" + UUID.randomUUID().toString().substring(0, 5).toUpperCase();
        User newUser = new User(newId, username.trim(), password.trim(), email.trim(), "USER");
        userRepository.add(newUser);
        return true;
    }

    public User getUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    public User getUserById(String userId) {
        return userRepository.findById(userId);
    }

    public List<User> getAllUsers() {
        return userRepository.getAll();
    }
}
