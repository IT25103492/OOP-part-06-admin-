package ui;

// ui/AdminDashboard.java
import model.Admin;
import service.AdminService;
import java.util.List;
import java.util.Scanner;

public class AdminDashboard {

    private AdminService adminService = new AdminService();
    private Scanner scanner = new Scanner(System.in);

    public void start() {
        int choice;
        do {
            System.out.println("\n====== ADMIN MANAGEMENT ======");
            System.out.println("1. Add Admin");
            System.out.println("2. View All Admins");
            System.out.println("3. Update Admin");
            System.out.println("4. Delete Admin");
            System.out.println("5. View Dashboard");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1 -> addAdmin();
                case 2 -> viewAdmins();
                case 3 -> updateAdmin();
                case 4 -> deleteAdmin();
                case 5 -> adminService.showDashboard();
                case 0 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }

    private void addAdmin() {
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();
        System.out.print("Role (SUPER_ADMIN / MANAGER): ");
        String role = scanner.nextLine();
        System.out.print("Privileges (ALL / READ_ONLY): ");
        String privileges = scanner.nextLine();

        adminService.createAdmin(name, email, password, role, privileges);
    }

    private void viewAdmins() {
        List<Admin> admins = adminService.getAllAdmins();
        if (admins.isEmpty()) {
            System.out.println("No admins found.");
        } else {
            for (Admin a : admins) {
                System.out.println("ID: " + a.getUserId() + " | " + a.getName() +
                        " | " + a.getEmail() + " | Role: " + a.getRole());
            }
        }
    }

    private void updateAdmin() {
        System.out.print("Enter Admin ID to update: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("New Role: ");
        String role = scanner.nextLine();
        System.out.print("New Privileges: ");
        String privileges = scanner.nextLine();
        adminService.updateAdmin(id, role, privileges);
    }

    private void deleteAdmin() {
        System.out.print("Enter Admin ID to delete: ");
        int id = scanner.nextInt();
        adminService.deleteAdmin(id);
    }

    // Main method to test your component alone
    public static void main(String[] args) {
        new AdminDashboard().start();
    }
}