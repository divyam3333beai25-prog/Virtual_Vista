package virtualvista.service;

import virtualvista.model.User;
import virtualvista.repository.UserRepository;

/**
 * Service class handling session authentication, login checks, and active user state.
 * Demonstrates: Session state management and authentication logic.
 */
public class AuthenticationService {
    private final UserRepository userRepository;
    private User currentUser;

    public AuthenticationService(UserRepository userRepository) {
        this.userRepository = userRepository;
        this.currentUser = null;
    }

    public boolean login(String username, String password) {
        if (username == null || password == null) {
            return false;
        }
        User user = userRepository.findByUsername(username.trim());
        if (user != null && user.getPassword().equals(password.trim())) {
            this.currentUser = user;
            return true;
        }
        return false;
    }

    public void logout() {
        this.currentUser = null;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public boolean isAuthenticated() {
        return currentUser != null;
    }

    public boolean isAdmin() {
        return currentUser != null && currentUser.isAdmin();
    }
}
