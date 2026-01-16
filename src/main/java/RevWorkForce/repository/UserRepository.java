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
                        rs.getString("role")
                );
            }
        } catch (Exception e) { e.printStackTrace(); }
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
                        rs.getString("role")
                ));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }
}
