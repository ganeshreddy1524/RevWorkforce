package RevWorkForce.repository;

import RevWorkForce.model.Notification;
import RevWorkForce.util.DBUtil;
import java.sql.*;
import java.util.*;

public class NotificationRepository {

    public List<Notification> getNotifications(String empId) {
        List<Notification> list = new ArrayList<>();
        String sql = "SELECT * FROM notifications WHERE emp_id=? ORDER BY created_at DESC";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, empId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new Notification(
                        rs.getInt("id"),
                        rs.getString("emp_id"),
                        rs.getString("message"),
                        rs.getBoolean("is_read"),
                        rs.getTimestamp("created_at")
                ));
            }

        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    public void markAsRead(int id) {
        String sql = "UPDATE notifications SET is_read=TRUE WHERE id=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }
    public void addNotification(String empId, String message) {
        String sql = "INSERT INTO notifications (emp_id, message) VALUES (?,?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, empId);
            ps.setString(2, message);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
