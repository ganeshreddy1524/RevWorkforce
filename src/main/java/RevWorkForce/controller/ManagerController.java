package RevWorkForce.controller;

import RevWorkForce.model.User;
import RevWorkForce.service.EmployeeService;
import RevWorkForce.service.LeaveManagerService;
import RevWorkForce.service.ManagerService;
import RevWorkForce.service.NotificationService;
import RevWorkForce.util.InputUtil;

public class ManagerController {

    private final User user;
    private final LeaveManagerService leaveService = new LeaveManagerService();
    private final ManagerService managerService = new ManagerService();
    private final NotificationService notificationService = new NotificationService();
    private final EmployeeService employeeService=new EmployeeService();


    public ManagerController(User user) {
        this.user = user;
    }

    public void menu() {
        boolean running = true;

        while (running) {
            System.out.println("\n==== MANAGER MENU ====");
            System.out.println("Welcome, " + user.getName());
            System.out.println("1. View Profile (Employee Feature)");
            System.out.println("2. Edit Profile (Employee Feature)");
            System.out.println("3. View Directory");
            System.out.println("4. View Notifications");
            System.out.println("5. View Pending Leave Requests");
            System.out.println("6. Approve Leave");
            System.out.println("7. Reject Leave");
            System.out.println("8. View Team Members");
            System.out.println("9. View Team Leave Calendar");
            System.out.println("10. View Team Leave Balances");
            System.out.println("11. Review Team Performance Documents");
            System.out.println("12. Rate Employee Performance");
            System.out.println("13. Review Employee Goals");
            System.out.println("14. View Team Goal Status");
            System.out.println("15. View Team Structure");
            System.out.println("16. View Team Performance Summary Report");
            System.out.println("17.View Team Attendance Summary");

            System.out.println("18. Logout");

            int choice = InputUtil.readInt("Select: ");

            switch (choice) {
                case 1 -> viewProfile();
                case 2 -> editProfile();
                case 3 -> viewDirectory();
                case 4 -> viewNotifications();
                case 5 -> viewPendingLeaves();
                case 6 -> approveLeave();
                case 7 -> rejectLeave();
                case 8 -> viewTeamMembers();
                case 9 -> viewTeamLeaveCalendar();
                case 10 -> viewTeamLeaveBalances();
                case 11 -> reviewTeamPerformanceDocs();
                case 12 -> rateEmployeePerformance();
                case 13 -> reviewEmployeeGoals();
                case 14 -> viewTeamGoalStatus();
                case 15 -> viewTeamStructure();
                case 16 -> viewTeamPerformanceSummary();
                case 17 -> viewTeamAttendanceSummary();

                case 18 -> {
                    System.out.println("Logged out successfully.");
                    running = false;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
    private void viewProfile() {
        var profile = employeeService.getProfile(user.getEmpId());

        System.out.println("\n---- PROFILE ----");

        if (profile == null) {
            System.out.println("No profile found!");
            return;
        }

        System.out.println("ID: " + profile.getEmpId());
        System.out.println("Phone: " + profile.getPhone());
        System.out.println("Address: " + profile.getAddress());
        System.out.println("Emergency Contact: " + profile.getEmergencyContact());
        System.out.println("Manager: " + profile.getManagerId());
    }
    private void editProfile() {
        var profile = employeeService.getProfile(user.getEmpId());

        if (profile == null) {
            System.out.println("No profile found!");
            return;
        }

        String phone = InputUtil.readString("Phone (" + profile.getPhone() + "): ");
        String addr = InputUtil.readString("Address (" + profile.getAddress() + "): ");
        String emg = InputUtil.readString("Emergency (" + profile.getEmergencyContact() + "): ");

        profile.setPhone(phone);
        profile.setAddress(addr);
        profile.setEmergencyContact(emg);

        employeeService.updateProfile(profile);

        System.out.println("Profile updated!");
    }
    private void viewDirectory() {
        var employees = employeeService.getDirectory();

        System.out.println("\n---- EMPLOYEE DIRECTORY ----");

        for (var emp : employees) {
            System.out.println(emp.getEmpId() + " | " + emp.getName() + " | "
                    + emp.getEmail() + " | " + emp.getDepartment() + " | " + emp.getRole());
        }
    }
    private void viewNotifications() {
        var notes = notificationService.getNotifications(user.getEmpId());

        System.out.println("\n---- NOTIFICATIONS ----");

        if (notes.isEmpty()) {
            System.out.println("No notifications.");
            return;
        }

        for (var n : notes) {
            System.out.println((n.isRead() ? "[READ] " : "[NEW] ")
                    + n.getMessage() + " at " + n.getCreatedAt());

            if (!n.isRead()) notificationService.markAsRead(n.getId());
        }
    }

    private void viewPendingLeaves() {
        var list = leaveService.getPendingTeamRequests(user.getEmpId());

        System.out.println("\n----- Pending Leave Requests -----");

        if (list.isEmpty()) {
            System.out.println("No pending leave requests.");
            return;
        }

        for (var r : list) {
            System.out.println(
                    r.getId() + " | " +
                            r.getEmpId() + " | " +
                            r.getLeaveType() + " | " +
                            r.getStartDate() + " to " +
                            r.getEndDate() + " | Reason: " + r.getReason()
            );
        }
    }

    private void approveLeave() {
        int id = InputUtil.readInt("Enter Request ID: ");
        String empId = InputUtil.readString("Employee ID: ");
        String comment = InputUtil.readString("Comment: ");

        leaveService.approve(id, empId, comment);
        System.out.println("Leave Approved!");
    }

    private void rejectLeave() {
        int id = InputUtil.readInt("Enter Request ID: ");
        String empId = InputUtil.readString("Employee ID: ");
        String comment = InputUtil.readString("Comment: ");

        leaveService.reject(id, empId, comment);
        System.out.println("Leave Rejected!");
    }
    private void viewTeamMembers() {
        var team = managerService.getTeamMembers(user.getEmpId());
        System.out.println("\n---- TEAM MEMBERS ----");

        if (team.isEmpty()) {
            System.out.println("No direct reportees found.");
            return;
        }

        for (var emp : team) {
            System.out.println(emp.getEmpId() + " | " + emp.getName() + " | " + emp.getDepartment() + " | " + emp.getRole());
        }
    }
    private void viewTeamLeaveCalendar() {
        var list = managerService.getTeamLeaveCalendar(user.getEmpId());
        System.out.println("\n---- TEAM LEAVE CALENDAR ----");

        if (list.isEmpty()) {
            System.out.println("No leave records found.");
            return;
        }

        for (var r : list) {
            System.out.println(r.getEmpId() + " | " + r.getLeaveType() + " | " +
                    r.getStartDate() + " to " + r.getEndDate() + " | " + r.getStatus());
        }
    }
    private void viewTeamLeaveBalances() {
        var list = managerService.getTeamLeaveBalances(user.getEmpId());
        System.out.println("\n---- TEAM LEAVE BALANCES ----");

        if (list.isEmpty()) {
            System.out.println("No leave balance records found.");
            return;
        }

        for (var b : list) {
            System.out.println(b.getEmpId() + " | Casual: " + b.getCasual() +
                    " | Sick: " + b.getSick() + " | Paid: " + b.getPaid());
        }
    }
    private void reviewTeamPerformanceDocs() {
        var list = managerService.getTeamPerformanceDocs(user.getEmpId());
        System.out.println("\n---- TEAM PERFORMANCE REVIEWS ----");

        if (list.isEmpty()) {
            System.out.println("No performance reviews found.");
            return;
        }

        for (var r : list) {
            System.out.println(r.getId() + " | " + r.getEmpId() + " | Self Rating: " +
                    r.getSelfRating() + " | Deliverables: " + r.getDeliverables());
        }
    }
    private void rateEmployeePerformance() {
        String empId = InputUtil.readString("Employee ID: ");
        int rating = InputUtil.readInt("Rating (1-5): ");
        String comment = InputUtil.readString("Comment: ");

        managerService.rateByEmployee(empId, rating, comment);
        System.out.println("Manager review submitted!");
    }

    private void reviewEmployeeGoals() {
        var goals = managerService.getTeamGoals(user.getEmpId());
        System.out.println("\n---- TEAM GOALS ----");

        if (goals.isEmpty()) {
            System.out.println("No goals found.");
            return;
        }

        for (var g : goals) {
            System.out.println(g.getId() + " | " + g.getEmpId() + " | " +
                    g.getDescription() + " | Deadline: " + g.getDeadline() +
                    " | Priority: " + g.getPriority() + " | Status: " + g.getStatus());
        }
    }
    private void viewTeamGoalStatus() {
        var stats = managerService.getTeamGoalStatus(user.getEmpId());
        System.out.println("\n---- TEAM GOAL STATUS ----");

        if (stats.isEmpty()) {
            System.out.println("No goal stats available.");
            return;
        }

        for (var s : stats) {
            System.out.println(s.getStatus() + " : " + s.getCount());
        }
    }
    private void viewTeamStructure() {
        var team = managerService.getTeamHierarchy(user.getEmpId());
        System.out.println("\n---- TEAM STRUCTURE ----");

        if (team.isEmpty()) {
            System.out.println("No direct reportees.");
            return;
        }

        for (var emp : team) {
            System.out.println(emp.getEmpId() + " | " + emp.getName() +
                    " | " + emp.getDepartment() + " | " + emp.getRole());
        }
    }
    private void viewTeamPerformanceSummary() {
        var summary = managerService.getTeamSummary(user.getEmpId());
        System.out.println("\n---- TEAM PERFORMANCE SUMMARY ----");

        System.out.println("Average Rating : " + summary.getAverageRating());
        System.out.println("Total Reviews  : " + summary.getTotalReviews());
        System.out.println("Pending Reviews: " + summary.getPendingReviews());
    }
    private void viewTeamAttendanceSummary() {
        var attendance = managerService.getTeamAttendanceSummary(user.getEmpId());
        System.out.println("\n---- TEAM ATTENDANCE SUMMARY ----");

        if (attendance.isEmpty()) {
            System.out.println("No attendance records found.");
            return;
        }

        for (var a : attendance) {
            System.out.println(a.getEmpId() + " | " + a.getDate() + " | " + a.getStatus());
        }
    }





}
