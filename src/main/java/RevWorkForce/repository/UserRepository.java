package RevWorkForce.repository;

import RevWorkForce.model.User;
import RevWorkForce.util.DBUtil;

import java.sql.*;
import java.util.*;

public class UserRepository {


    public User login(String empId, String password) {
        String sql = "SELECT * FROM users WHERE emp_id=? AND password=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, empId);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new User(
                        rs.getString("emp_id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("department"),
                        rs.getString("role"),
                        rs.getString("designation")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<User> getAllEmployees() {
        List<User> list = new ArrayList<>();
        String sql = "SELECT * FROM users ORDER BY emp_id";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new User(
                        rs.getString("emp_id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("department"),
                        rs.getString("role"),
                        rs.getString("designation")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // ⭐ NEW: Fetch Reporting Manager of an Employee
    public User getManager(String empId) {
        String sql = """
            SELECT m.emp_id,
                   m.name,
                   m.email,
                   m.department,
                   m.role,
                   m.designation
            FROM users u
            JOIN users m ON u.manager_id = m.emp_id
            WHERE u.emp_id = ?
            """;

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, empId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new User(
                        rs.getString("emp_id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("department"),
                        rs.getString("role"),
                        rs.getString("designation")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null; // manager not found or empId doesn't exist
    }
    public List<User> getUsersByManager(String managerId) {
        List<User> list = new ArrayList<>();
        String sql = "SELECT * FROM users WHERE manager_id = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, managerId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new User(
                        rs.getString("emp_id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("department"),
                        rs.getString("role"),
                        rs.getString("designation")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    public List<User> getTeamHierarchy(String managerId) {
        List<User> list = new ArrayList<>();
        String sql = """
        SELECT u.emp_id, u.name, u.email, u.department, u.role, u.designation, m.name AS manager_name
        FROM users u
        LEFT JOIN users m ON u.manager_id = m.emp_id
        WHERE u.manager_id = ?
    """;

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, managerId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new User(
                        rs.getString("emp_id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("department"),
                        rs.getString("role"),
                        rs.getString("designation")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }


}

