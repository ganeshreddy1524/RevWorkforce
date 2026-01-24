package RevWorkForce.repository;

import RevWorkForce.model.LeaveRequest;
import RevWorkForce.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LeaveManagerRepository {

    public List<LeaveRequest> getTeamPendingRequests(String managerId) {
        String sql = """
            SELECT lr.* FROM leave_requests lr
            JOIN employee_profiles ep ON lr.emp_id = ep.emp_id
            WHERE ep.manager_id = ? AND lr.status = 'PENDING'
            ORDER BY lr.applied_on DESC
        """;

        List<LeaveRequest> list = new ArrayList<>();

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, managerId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new LeaveRequest(
                        rs.getInt("id"),
                        rs.getString("emp_id"),
                        rs.getString("leave_type"),
                        rs.getDate("start_date"),
                        rs.getDate("end_date"),
                        rs.getString("reason"),
                        rs.getString("status"),
                        rs.getTimestamp("applied_on"),
                        rs.getString("manager_comment")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public void updateStatus(int id, String status, String comment) {
        String sql = "UPDATE leave_requests SET status=?, manager_comment=? WHERE id=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setString(2, comment);
            ps.setInt(3, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

