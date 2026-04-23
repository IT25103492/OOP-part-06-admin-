package model;

// model/Admin.java
public class Admin extends User {

    private String role;        // e.g., "SUPER_ADMIN", "MANAGER"
    private String privileges;  // e.g., "ALL", "READ_ONLY"

    public Admin(int userId, String name, String email, String password, String role, String privileges) {
        super(userId, name, email, password); // calls User constructor
        this.role = role;
        this.privileges = privileges;
    }

    // Getters and Setters
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getPrivileges() { return privileges; }
    public void setPrivileges(String privileges) { this.privileges = privileges; }

    // Overriding parent method = Polymorphism
    @Override
    public void displayInfo() {
        System.out.println("Admin: " + getName() + " | Role: " + role + " | Privileges: " + privileges);
    }
}