package RevWorkForce.repository;

import RevWorkForce.model.EmployeeProfile;
import RevWorkForce.util.DBUtil;
import java.sql.*;

public class EmployeeProfileRepository {

    public EmployeeProfile getProfile(String empId) {
        String sql = "SELECT * FROM employee_profiles WHERE emp_id=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, empId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new EmployeeProfile(
                        rs.getString("emp_id"),
                        rs.getString("phone"),
                        rs.getString("address"),
                        rs.getString("emergency_contact"),
                        rs.getString("manager_id")
                );
            }
        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }

    public void updateProfile(EmployeeProfile profile) {
        String sql = "UPDATE employee_profiles SET phone=?, address=?, emergency_contact=? WHERE emp_id=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, profile.getPhone());
            ps.setString(2, profile.getAddress());
            ps.setString(3, profile.getEmergencyContact());
            ps.setString(4, profile.getEmpId());
            ps.executeUpdate();

        } catch (Exception e) { e.printStackTrace(); }
    }
}
