package RevWorkForce.repository;

import RevWorkForce.model.Attendance;
import RevWorkForce.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class AttendanceRepository {

    public List<Attendance> getTeamAttendance(String managerId) {
        List<Attendance> list = new ArrayList<>();

        String sql = """
            SELECT a.*
            FROM attendance a
            JOIN users u ON a.emp_id = u.emp_id
            WHERE u.manager_id = ?
            ORDER BY a.date DESC
        """;

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, managerId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new Attendance(
                        rs.getInt("id"),
                        rs.getString("emp_id"),
                        rs.getDate("date"),
                        rs.getString("status")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}

