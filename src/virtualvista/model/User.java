package virtualvista.model;

/**
 * Base User class representing any registered account in VirtualVista.
 * Demonstrates: Encapsulation, JavaBeans conventions, and toString() overriding.
 */
public class User {
    private String userId;
    private String username;
    private String password;
    private String email;
    private String role; // "USER" or "ADMIN"

    public User() {
    }

    public User(String userId, String username, String password, String email, String role) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.email = email;
        this.role = role;
    }

    // Overloaded constructor for regular users default role
    public User(String userId, String username, String password, String email) {
        this(userId, username, password, email, "USER");
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public boolean isAdmin() {
        return "ADMIN".equalsIgnoreCase(this.role);
    }

    @Override
    public String toString() {
        return "User [ID=" + userId + ", Username=" + username + ", Email=" + email + ", Role=" + role + "]";
    }
}
