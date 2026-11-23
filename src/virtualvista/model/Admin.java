package virtualvista.model;

/**
 * Admin class representing system administrators with elevated permissions.
 * Demonstrates: Inheritance (extends User), super() constructor invocation, and method overriding.
 */
public class Admin extends User {
    private String department;

    public Admin() {
        super();
        setRole("ADMIN");
    }

    public Admin(String userId, String username, String password, String email, String department) {
        super(userId, username, password, email, "ADMIN");
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return "Admin [ID=" + getUserId() + ", Username=" + getUsername() + ", Department=" + department + "]";
    }
}
