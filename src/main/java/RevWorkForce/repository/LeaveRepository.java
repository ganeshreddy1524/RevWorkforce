package RevWorkForce.repository;

import RevWorkForce.model.LeaveRequest;
import RevWorkForce.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LeaveRepository {

    public void applyLeave(String empId, String type, Date start, Date end, String reason) {
        String sql = "INSERT INTO leave_requests (emp_id, leave_type, start_date, end_date, reason) VALUES (?,?,?,?,?)";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, empId);
            ps.setString(2, type);
            ps.setDate(3, start);
            ps.setDate(4, end);
            ps.setString(5, reason);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<LeaveRequest> getLeaveHistory(String empId) {
        List<LeaveRequest> list = new ArrayList<>();
        String sql = "SELECT * FROM leave_requests WHERE emp_id=? ORDER BY applied_on DESC";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, empId);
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
                        rs.getString("manager_comment") // Only if added in Part‑3
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public void cancelLeave(int id) {
        String sql = "UPDATE leave_requests SET status='CANCELLED' WHERE id=? AND status='PENDING'";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public List<LeaveRequest> getTeamLeaves(String managerId) {
        List<LeaveRequest> list = new ArrayList<>();

        String sql = """
        SELECT lr.*
        FROM leave_requests lr
        JOIN users u ON lr.emp_id = u.emp_id
        WHERE u.manager_id = ?
        ORDER BY lr.start_date
    """;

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

}
