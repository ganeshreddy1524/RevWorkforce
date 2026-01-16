package RevWorkForce.controller;

import RevWorkForce.model.*;
import RevWorkForce.service.*;
import RevWorkForce.util.InputUtil;
import java.util.List;

public class EmployeeController {

    private final User user;
    private final EmployeeService employeeService = new EmployeeService();
    private final NotificationService notificationService = new NotificationService();

    public EmployeeController(User user) {
        this.user = user;
    }

    public void menu() {
        boolean running = true;
        while (running) {
            System.out.println("\n===== EMPLOYEE MENU =====");
            System.out.println("1. View Profile");
            System.out.println("2. Edit Profile");
            System.out.println("3. View Directory");
            System.out.println("4. View Notifications");
            System.out.println("5. Logout");

            int choice = InputUtil.readInt("Select: ");

            switch (choice) {
                case 1 -> viewProfile();
                case 2 -> editProfile();
                case 3 -> viewDirectory();
                case 4 -> viewNotifications();
                case 5 ->  {
                    running=false;
                    System.out.print("loggedout successfully") ;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    private void viewProfile() {
        EmployeeProfile profile = employeeService.getProfile(user.getEmpId());
        if (profile == null) { System.out.println("No profile found!"); return; }

        System.out.println("\n---- PROFILE ----");
        System.out.println("ID: " + profile.getEmpId());
        System.out.println("Phone: " + profile.getPhone());
        System.out.println("Address: " + profile.getAddress());
        System.out.println("Emergency Contact: " + profile.getEmergencyContact());
        System.out.println("Manager: " + profile.getManagerId());
    }

    private void editProfile() {
        EmployeeProfile profile = employeeService.getProfile(user.getEmpId());
        if (profile == null) { System.out.println("No profile found!"); return; }

        String phone = InputUtil.readString("Phone (" + profile.getPhone() + "): ");
        String addr = InputUtil.readString("Address (" + profile.getAddress() + "): ");
        String emg  = InputUtil.readString("Emergency (" + profile.getEmergencyContact() + "): ");

        profile.setPhone(phone);
        profile.setAddress(addr);
        profile.setEmergencyContact(emg);

        employeeService.updateProfile(profile);
        System.out.println("Profile updated!");
    }

    private void viewDirectory() {
        List<User> employees = employeeService.getDirectory();
        System.out.println("\n---- EMPLOYEE DIRECTORY ----");
        for (User emp : employees) {
            System.out.println(emp.getEmpId()+" | "+emp.getName()+" | "+emp.getEmail()+" | "+emp.getDepartment()+" | "+emp.getRole());
        }
    }

    private void viewNotifications() {
        List<Notification> notes = notificationService.getNotifications(user.getEmpId());
        System.out.println("\n---- NOTIFICATIONS ----");

        for (Notification n : notes) {
            System.out.println((n.isRead() ? "[READ] " : "[NEW] ") + n.getMessage() + " at " + n.getCreatedAt());
            if (!n.isRead()) notificationService.markAsRead(n.getId());
        }
    }
}
