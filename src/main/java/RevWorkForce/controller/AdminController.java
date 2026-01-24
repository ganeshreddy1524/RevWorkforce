package RevWorkForce.controller;
import RevWorkForce.repository.AdminRepository;

import RevWorkForce.model.User;
import RevWorkForce.service.AdminService;
import RevWorkForce.model.Employee;
import java.util.*;
import RevWorkForce.util.InputUtil;

public class AdminController {

    private final User admin;
    private final AdminService service = new AdminService(new AdminRepository());



    public AdminController(User admin) {
        this.admin = admin;
    }

    public void menu() {
        boolean running = true;

        while (running) {
            System.out.println("\n===== Admin Dashboard =====");
            System.out.println("Welcome, " + admin.getName());
            System.out.println("---------------------------");
            System.out.println("1. Add New Employee");
            System.out.println("2. Update Employee Information");
            System.out.println("3. View All Employees");
            System.out.println("4. Search Employee");
            System.out.println("5. Deactivate Employee");
            System.out.println("6. Reactivate Employee");
            System.out.println("7. Assign / Change Reporting Manager");
            System.out.println("8. Configure Leave Types & Quotas");
            System.out.println("9. Adjust Leave Balance Manually");
            System.out.println("10. Set Holiday Calendar");
            System.out.println("11. Manage Departments & Designations");
            System.out.println("12. Configure Performance Review Cycles");
            System.out.println("13. View System Audit Logs");
            System.out.println("14. Logout");

            int choice = InputUtil.readInt("Select: ");

            switch (choice) {
                case 1 -> addEmployee();
                case 2 -> updateEmployee();
                case 3 -> viewAllEmployees();
                case 4 -> searchEmployee();
                case 5 -> deactivateEmployee();
                case 6 -> reactivateEmployee();
                case 7 -> assignManager();
                case 8 -> configureLeaveQuotas();
                case 9 -> adjustLeaveBalance();
                case 10 -> setHolidayCalendar();
                case 11 -> manageDepartments();
                case 12 -> configureReviewCycles();
                case 13 -> viewAuditLogs();
                case 14 -> { System.out.println("Logged out!"); running = false; }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    // --- IMPLEMENTATIONS BELOW ---

    private void addEmployee() {
        System.out.println("\n--- Add Employee ---");
        String id = InputUtil.readString("Employee ID: ");
        String name = InputUtil.readString("Name: ");
        String email = InputUtil.readString("Email: ");
        String dept = InputUtil.readString("Department: ");
        String desig = InputUtil.readString("Designation: ");
        String password = InputUtil.readString("Password: ");
        String role = InputUtil.readString("Role (EMPLOYEE/MANAGER): ");
        String managerId = InputUtil.readString("Manager ID (optional): ");

        Employee emp = new Employee(id, name, email, dept, desig, "ACTIVE");
        String result = service.addEmployee(emp, password, role, managerId);
        System.out.println(result);
    }

    private void updateEmployee() {
        System.out.println("\n--- Update Employee Info ---");
        String id = InputUtil.readString("Employee ID: ");
        String name = InputUtil.readString("New Name: ");
        String email = InputUtil.readString("New Email: ");
        String dept = InputUtil.readString("New Department: ");
        String desig = InputUtil.readString("New Designation: ");

        Employee emp = new Employee(id, name, email, dept, desig, "ACTIVE");
        String result = service.updateEmployee(emp);
        System.out.println(result);
    }

    private void viewAllEmployees() {
        System.out.println("\n--- Employee Directory ---");
        List<Employee> list = service.getAllEmployees();
        if (list.isEmpty()) {
            System.out.println("No employees found!");
            return;
        }
        list.forEach(e -> System.out.println(
                e.getEmpId()+" | "+e.getName()+" | "+e.getEmail()+" | "+
                        e.getDepartment()+" | "+e.getDesignation()+" | "+e.getStatus()
        ));
    }

    private void searchEmployee() {
        System.out.println("\n--- Search Employee ---");
        String key = InputUtil.readString("Enter name/ID/department: ");
        List<Employee> list = service.search(key);
        if (list.isEmpty()) {
            System.out.println("No matching records!");
            return;
        }
        list.forEach(e -> System.out.println(
                e.getEmpId()+" | "+e.getName()+" | "+e.getEmail()+" | "+
                        e.getDepartment()+" | "+e.getDesignation()+" | "+e.getStatus()
        ));
    }

    private void deactivateEmployee() {
        System.out.println("\n--- Deactivate Employee ---");
        String id = InputUtil.readString("Employee ID: ");
        System.out.println(service.deactivate(id));
    }

    private void reactivateEmployee() {
        System.out.println("\n--- Reactivate Employee ---");
        String id = InputUtil.readString("Employee ID: ");
        System.out.println(service.reactivate(id));
    }

    private void assignManager() {
        System.out.println("\n--- Assign Manager ---");
        String empId = InputUtil.readString("Employee ID: ");
        String managerId = InputUtil.readString("Manager ID: ");
        System.out.println(service.assignManager(empId, managerId));
    }

    private void configureLeaveQuotas() {
        System.out.println("\n--- Configure Leave Quotas ---");
        String id = InputUtil.readString("Employee ID: ");
        int cl = InputUtil.readInt("Casual Leaves: ");
        int sl = InputUtil.readInt("Sick Leaves: ");
        int pl = InputUtil.readInt("Paid Leaves: ");
        System.out.println(service.setLeaveQuotas(id, cl, sl, pl));
    }

    private void adjustLeaveBalance() {
        System.out.println("\n--- Adjust Leave Balance ---");
        String id = InputUtil.readString("Employee ID: ");
        String type = InputUtil.readString("Leave Type (casual/sick/paid): ");
        int days = InputUtil.readInt("Days to adjust (+/-): ");
        System.out.println(service.adjustLeaveBalance(id, type, days));
    }

    private void setHolidayCalendar() {
        System.out.println("\n--- Add Holiday ---");
        String date = InputUtil.readString("Date (YYYY-MM-DD): ");
        String name = InputUtil.readString("Holiday Name: ");
        System.out.println(service.addHoliday(date, name));
    }

    private void manageDepartments() {
        System.out.println("\n--- Add Department / Designation ---");
        String type = InputUtil.readString("Type (dept/desig): ");
        if (type.equalsIgnoreCase("dept")) {
            String dept = InputUtil.readString("Department Name: ");
            System.out.println(service.addDepartment(dept));
        } else {
            String desig = InputUtil.readString("Designation Name: ");
            System.out.println(service.addDesignation(desig));
        }
    }

    private void configureReviewCycles() {
        System.out.println("\n--- Create Review Cycle ---");
        String name = InputUtil.readString("Cycle Name: ");
        String start = InputUtil.readString("Start Date (YYYY-MM-DD): ");
        String end = InputUtil.readString("End Date (YYYY-MM-DD): ");
        System.out.println(service.createReviewCycle(name, start, end));
    }

    private void viewAuditLogs() {
        System.out.println("\n--- Audit Logs ---");
        List<String> logs = service.getAuditLogs();
        if (logs.isEmpty()) {
            System.out.println("No logs available!");
            return;
        }
        logs.forEach(System.out::println);
    }
}

