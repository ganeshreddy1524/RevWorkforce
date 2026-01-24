package RevWorkForce.service;

import RevWorkForce.model.Employee;
import RevWorkForce.repository.AdminRepository;
import RevWorkForce.util.AuditLogger;

import java.util.List;

public class AdminService {

    private final AdminRepository repo;

    public AdminService(AdminRepository repo) {
        this.repo = repo;
    }

    // 1. Add New Employee
    public String addEmployee(Employee emp, String password, String role, String managerId) {
        boolean exists = repo.exists(emp.getEmpId());
        if (exists) {
            return "Error: Employee ID already exists!";
        }
        repo.insertEmployee(emp, password, role, managerId);
        repo.createLeaveBalance(emp.getEmpId());

        AuditLogger.log("Added employee: " + emp.getEmpId());

        return "Employee added successfully!";
    }


    public String updateEmployee(Employee emp) {
        repo.updateEmployee(emp);
        AuditLogger.log("Updated employee: " + emp.getEmpId());
        return "Employee details updated!";
    }


    public List<Employee> getAllEmployees() {
        return repo.getAllEmployees();
    }

    public List<Employee> search(String keyword) {
        return repo.searchEmployees(keyword);
    }

    public String deactivate(String empId) {
        repo.setActiveStatus(empId, false);
        AuditLogger.log("Deactivated employee: " + empId);
        return "Employee deactivated!";
    }


    public String reactivate(String empId) {
        repo.setActiveStatus(empId, true);
        AuditLogger.log("Reactivated employee: " + empId);
        return "Employee reactivated!";
    }


    public String assignManager(String empId, String managerId) {
        repo.assignManager(empId, managerId);
        AuditLogger.log("Assigned manager " + managerId + " to employee " + empId);
        return "Manager assigned successfully!";
    }


    public String setLeaveQuotas(String empId, int casual, int sick, int paid) {
        repo.updateLeaveBalance(empId, casual, sick, paid);
        AuditLogger.log("Updated leave quotas for: " + empId);
        return "Leave quotas updated!";
    }


    public String adjustLeaveBalance(String empId, String type, int days) {
        repo.adjustLeaveBalance(empId, type, days);
        AuditLogger.log("Adjusted leave balance ("+type+"="+days+") for: " + empId);
        return "Leave balance adjusted!";
    }


    public String addHoliday(String date, String name) {
        repo.insertHoliday(date, name);
        AuditLogger.log("Added holiday: " + name + " on " + date);
        return "Holiday added!";
    }


    public String addDepartment(String dept) {
        repo.insertDepartment(dept);
        AuditLogger.log("Added department: " + dept);
        return "Department added!";
    }


    public String addDesignation(String desig) {
        repo.insertDesignation(desig);
        AuditLogger.log("Added designation: " + desig);
        return "Designation added!";
    }


    public String createReviewCycle(String name, String start, String end) {
        repo.insertReviewCycle(name, start, end);
        return "Performance review cycle created!";
    }

    public List<String> getAuditLogs() {
        return repo.getAuditLogs();
    }
}
