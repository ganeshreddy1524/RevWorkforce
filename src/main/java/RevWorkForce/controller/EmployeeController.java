package RevWorkForce.controller;

import RevWorkForce.model.*;
import RevWorkForce.service.*;
import RevWorkForce.util.InputUtil;
import java.util.List;
import java.sql.Date;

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
            System.out.println("5. Apply Leave");
            System.out.println("6. View Leave History");
            System.out.println("7. Cancel Leave");
            System.out.println("8. View Leave Balance");
            System.out.println("9. View Holiday Calendar");
            System.out.println("10. View Manager Details");
            System.out.println("11. Create Performance Review");
            System.out.println("12. Add Goal");
            System.out.println("13. View Goals");
            System.out.println("14. Logout");


            int choice = InputUtil.readInt("Select: ");

            switch (choice) {
                case 1 -> viewProfile();
                case 2 -> editProfile();
                case 3 -> viewDirectory();
                case 4 -> viewNotifications();
                case 5 -> applyLeave();
                case 6 -> viewHistory();
                case 7 -> cancelLeave();
                case 8 -> viewBalance();
                case 9 -> viewHolidays();
                case 10 -> viewManager();
                case 11 -> createReview();
                case 12 -> addGoal();
                case 13 -> viewGoals();
                case 14 ->  {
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
    private final LeaveService leaveService = new LeaveService();

    private void applyLeave() {
        String type = InputUtil.readString("Leave Type (CASUAL/SICK/PAID): ");
        Date start = Date.valueOf(InputUtil.readString("Start Date (YYYY-MM-DD): "));
        Date end = Date.valueOf(InputUtil.readString("End Date (YYYY-MM-DD): "));
        String reason = InputUtil.readString("Reason: ");
        leaveService.apply(user.getEmpId(), type, start, end, reason);
        System.out.println("Leave Applied!");
    }

    private void viewHistory() {
        List<LeaveRequest> list = leaveService.history(user.getEmpId());
        System.out.println("\n---- Leave History ----");
        for (LeaveRequest r : list) {
            System.out.println(r.getId()+" | "+r.getLeaveType()+" | "+r.getStartDate()+" to "+r.getEndDate()+" | "+r.getStatus());
        }
    }

    private void cancelLeave() {
        int id = InputUtil.readInt("Enter Leave ID to cancel: ");
        leaveService.cancel(id);
        System.out.println("Leave Cancelled (if pending)!");
    }
    private void viewBalance() {
        LeaveBalance bal = leaveService.getBalance(user.getEmpId());
        System.out.println("\n---- Leave Balance ----");
        System.out.println("Casual: "+bal.getCasual());
        System.out.println("Sick: "+bal.getSick());
        System.out.println("Paid: "+bal.getPaid());
    }
    private void viewHolidays() {
        System.out.println("\n---- Holidays ----");
        leaveService.holidays().forEach(System.out::println);
    }
    private void viewManager() {
        User m = employeeService.getManager(user.getEmpId());
        if (m == null) {
            System.out.println("No manager assigned.");
            return;
        }
        System.out.println("\n---- MANAGER DETAILS ----");
        System.out.println("ID: " + m.getEmpId());
        System.out.println("Name: " + m.getName());
        System.out.println("Email: " + m.getEmail());
        System.out.println("Department: " + m.getDepartment());
        System.out.println("Designation: " + m.getDesignation());
    }
    private void createReview() {
        System.out.println("\n--- Performance Review ---");
        String deliverables = InputUtil.readString("Deliverables: ");
        String accomplishments = InputUtil.readString("Accomplishments: ");
        int rating = InputUtil.readInt("Self Rating (1-5): ");

        employeeService.createReview(user.getEmpId(), deliverables, accomplishments, rating);
        System.out.println("Review Submitted!");
    }
    private void addGoal() {
        System.out.println("\n--- New Goal ---");
        String desc = InputUtil.readString("Description: ");
        Date deadline = Date.valueOf(InputUtil.readString("Deadline (YYYY-MM-DD): "));
        String priority = InputUtil.readString("Priority (LOW/MEDIUM/HIGH): ");
        String metrics = InputUtil.readString("Success Metrics: ");

        employeeService.addGoal(user.getEmpId(), desc, deadline, priority, metrics);
        System.out.println("Goal Added!");
    }

    private void viewGoals() {
        List<Goal> goals = employeeService.getGoals(user.getEmpId());
        if (goals.isEmpty()) {
            System.out.println("No goals found!");
            return;
        }
        System.out.println("\n--- Goals ---");
        for (Goal g : goals) {
            System.out.println(g.getId()+" | "+g.getDescription()+" | "+g.getDeadline()+
                    " | "+g.getPriority()+" | "+g.getStatus());
        }
    }


}
