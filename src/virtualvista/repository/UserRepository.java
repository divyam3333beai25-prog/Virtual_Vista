package virtualvista.repository;

import virtualvista.model.User;
import virtualvista.model.Admin;
import virtualvista.util.FileManager;

import java.util.*;

/**
 * Repository class managing persistence for Users and Admins.
 * Demonstrates: Polymorphism (storing Admin inside User references), File persistence, and Map indexing.
 */
public class UserRepository {
    private final String filePath;
    private final Map<String, User> userMap; // Key: username.toLowerCase()

    public UserRepository(String filePath) {
        this.filePath = filePath;
        this.userMap = new LinkedHashMap<>();
        loadFromFile();
    }

    public synchronized void loadFromFile() {
        userMap.clear();
        List<String> lines = FileManager.readLines(filePath);
        for (String line : lines) {
            try {
                // Format: userId|username|password|email|role|optionalDepartment
                String[] parts = line.split("\\|", -1);
                if (parts.length >= 5) {
                    String id = parts[0];
                    String username = parts[1];
                    String password = parts[2];
                    String email = parts[3];
                    String role = parts[4];

                    User user;
                    if ("ADMIN".equalsIgnoreCase(role)) {
                        String dept = parts.length > 5 ? parts[5] : "Management";
                        user = new Admin(id, username, password, email, dept);
                    } else {
                        user = new User(id, username, password, email, role);
                    }
                    userMap.put(username.toLowerCase(), user);
                }
            } catch (Exception e) {
                System.err.println("[UserRepository] Error parsing line: " + line);
            }
        }
    }

    public synchronized void saveToFile() {
        List<String> lines = new ArrayList<>();
        for (User u : userMap.values()) {
            StringBuilder sb = new StringBuilder();
            sb.append(u.getUserId()).append("|")
              .append(u.getUsername()).append("|")
              .append(u.getPassword()).append("|")
              .append(u.getEmail()).append("|")
              .append(u.getRole());

            if (u instanceof Admin) {
                Admin adm = (Admin) u;
                sb.append("|").append(adm.getDepartment());
            } else {
                sb.append("|");
            }
            lines.add(sb.toString());
        }
        FileManager.writeAllLines(filePath, lines);
    }

    public List<User> getAll() {
        return new ArrayList<>(userMap.values());
    }

    public User findByUsername(String username) {
        if (username == null) return null;
        return userMap.get(username.trim().toLowerCase());
    }

    public User findById(String userId) {
        for (User u : userMap.values()) {
            if (u.getUserId().equalsIgnoreCase(userId)) {
                return u;
            }
        }
        return null;
    }

    public void add(User user) {
        userMap.put(user.getUsername().trim().toLowerCase(), user);
        saveToFile();
    }

    public boolean exists(String username) {
        return userMap.containsKey(username.trim().toLowerCase());
    }

    public int count() {
        return userMap.size();
    }
}
