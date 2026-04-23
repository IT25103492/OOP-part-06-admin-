package service;

// service/AdminService.java
import dao.AdminDAO;
import model.Admin;
import java.util.List;

public class AdminService {

    private AdminDAO adminDAO = new AdminDAO();

    public void createAdmin(String name, String email, String password, String role, String privileges) {
        // You can add validation logic here
        if (name.isEmpty() || email.isEmpty()) {
            System.out.println("Error: Name and email cannot be empty.");
            return;
        }
        Admin admin = new Admin(0, name, email, password, role, privileges);
        adminDAO.addAdmin(admin);
    }

    public List<Admin> getAllAdmins() {
        return adminDAO.getAllAdmins();
    }

    public Admin getAdminById(int id) {
        return adminDAO.getAdminById(id);
    }

    public boolean updateAdmin(int id, String role, String privileges) {
        return adminDAO.updateAdmin(id, role, privileges);
    }

    public boolean deleteAdmin(int id) {
        return adminDAO.deleteAdmin(id);
    }

    public void showDashboard() {
        System.out.println("=== ADMIN DASHBOARD ===");
        System.out.println("1. Manage Users");
        System.out.println("2. Manage Movies");
        System.out.println("3. Manage Halls");
        System.out.println("4. Manage Showtimes");
        System.out.println("5. Manage Bookings");
    }
}