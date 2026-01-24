package RevWorkForce.repository;

import RevWorkForce.model.Employee;
import RevWorkForce.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Types;
import java.util.*;

public class AdminRepository {

    // Check if employee already exists
    public boolean exists(String empId) {
        String sql = "SELECT emp_id FROM users WHERE emp_id=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, empId);
            ResultSet rs = ps.executeQuery();
            return rs.next();

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Insert employee basic info + login details
    public void insertEmployee(Employee emp, String password, String role, String managerId) {
        String sql = "INSERT INTO users(emp_id,name,email,department,designation,password,role,manager_id,status) "
                + "VALUES (?,?,?,?,?,?,?,?, 'ACTIVE')";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, emp.getEmpId());
            ps.setString(2, emp.getName());
            ps.setString(3, emp.getEmail());
            ps.setString(4, emp.getDepartment());
            ps.setString(5, emp.getDesignation());
            ps.setString(6, password);
            ps.setString(7, role);

            if (managerId == null || managerId.isEmpty()) {
                ps.setNull(8, Types.VARCHAR);
            } else {
                ps.setString(8, managerId);
            }

            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // Create initial leave balances
    public void createLeaveBalance(String empId) {
        String sql = "INSERT INTO leave_balance(emp_id,casual,sick,paid) VALUES (?,10,10,10)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, empId);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Update employee info
    public void updateEmployee(Employee emp) {
        String sql = "UPDATE users SET name=?, email=?, department=?, designation=? WHERE emp_id=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, emp.getName());
            ps.setString(2, emp.getEmail());
            ps.setString(3, emp.getDepartment());
            ps.setString(4, emp.getDesignation());
            ps.setString(5, emp.getEmpId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Fetch all employees
    public List<Employee> getAllEmployees() {
        List<Employee> list = new ArrayList<>();
        String sql = "SELECT emp_id,name,email,department,designation,status FROM users";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Employee(
                        rs.getString("emp_id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("department"),
                        rs.getString("designation"),
                        rs.getString("status")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Search by name/id/department
    public List<Employee> searchEmployees(String keyword) {
        List<Employee> list = new ArrayList<>();
        String sql = "SELECT emp_id,name,email,department,designation,status FROM users "
                + "WHERE emp_id like ? OR name like ? OR department like ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            String key = "%" + keyword + "%";
            ps.setString(1, key);
            ps.setString(2, key);
            ps.setString(3, key);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Employee(
                        rs.getString("emp_id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("department"),
                        rs.getString("designation"),
                        rs.getString("status")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Activate / deactivate
    public void setActiveStatus(String empId, boolean active) {
        String sql = "UPDATE users SET status=? WHERE emp_id=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, active ? "ACTIVE" : "INACTIVE");
            ps.setString(2, empId);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Assign manager
    public void assignManager(String empId, String managerId) {
        String sql = "UPDATE users SET manager_id=? WHERE emp_id=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, managerId);
            ps.setString(2, empId);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Update leave quotas
    public void updateLeaveBalance(String empId, int casual, int sick, int paid) {
        String sql = "UPDATE leave_balance SET casual=?, sick=?, paid=? WHERE emp_id=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, casual);
            ps.setInt(2, sick);
            ps.setInt(3, paid);
            ps.setString(4, empId);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Manually adjust leave balance
    public void adjustLeaveBalance(String empId, String type, int days) {
        String sql = "UPDATE leave_balance SET " + type.toLowerCase() + " = " + type.toLowerCase() + " + ? WHERE emp_id=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, days);
            ps.setString(2, empId);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Insert holiday
    public void insertHoliday(String date, String name) {
        String sql = "INSERT INTO holidays(holiday_date,name) VALUES(?,?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, date);
            ps.setString(2, name);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Insert department
    public void insertDepartment(String dept) {
        String sql = "INSERT INTO departments(name) VALUES(?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, dept);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Insert designation
    public void insertDesignation(String desig) {
        String sql = "INSERT INTO designations(name) VALUES(?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, desig);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Insert performance review cycle
    public void insertReviewCycle(String name, String start, String end) {
        String sql = "INSERT INTO review_cycles(name,start_date,end_date) VALUES(?,?,?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, start);
            ps.setString(3, end);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Fetch audit logs
    public List<String> getAuditLogs() {
        List<String> logs = new ArrayList<>();
        String sql = "SELECT action FROM audit_logs ORDER BY created_at DESC";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                logs.add(rs.getString("action"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return logs;
    }

}
