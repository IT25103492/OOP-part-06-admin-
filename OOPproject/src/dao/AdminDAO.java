package dao;

// dao/AdminDAO.java
import model.Admin;
import java.util.ArrayList;
import java.util.List;

public class AdminDAO {

    private List<Admin> adminList = new ArrayList<>();
    private int idCounter = 1;

    // CREATE - Add new admin
    public void addAdmin(Admin admin) {
        admin.setUserId(idCounter++);
        adminList.add(admin);
        System.out.println("Admin added successfully!");
    }

    // READ - Get all admins
    public List<Admin> getAllAdmins() {
        return adminList;
    }

    // READ - Find admin by ID
    public Admin getAdminById(int id) {
        for (Admin a : adminList) {
            if (a.getUserId() == id) return a;
        }
        return null;
    }

    // UPDATE - Modify admin privileges or role
    public boolean updateAdmin(int id, String newRole, String newPrivileges) {
        Admin a = getAdminById(id);
        if (a != null) {
            a.setRole(newRole);
            a.setPrivileges(newPrivileges);
            System.out.println("Admin updated!");
            return true;
        }
        return false;
    }

    // DELETE - Remove admin account
    public boolean deleteAdmin(int id) {
        Admin a = getAdminById(id);
        if (a != null) {
            adminList.remove(a);
            System.out.println("Admin removed!");
            return true;
        }
        return false;
    }
}
