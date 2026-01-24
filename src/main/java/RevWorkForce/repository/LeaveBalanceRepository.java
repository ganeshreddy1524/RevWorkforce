package RevWorkForce.repository;

import RevWorkForce.model.LeaveBalance;
import RevWorkForce.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class LeaveBalanceRepository {

    public LeaveBalance getBalance(String empId) {
        String sql = "SELECT * FROM leave_balance WHERE emp_id=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, empId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new LeaveBalance(
                        rs.getString("emp_id"),
                        rs.getInt("casual"),
                        rs.getInt("sick"),
                        rs.getInt("paid")
                );
            }
        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }

    public void deduct(String empId, String type, int days) {
        String column = switch (type) {
            case "CASUAL" -> "casual";
            case "SICK" -> "sick";
            default -> "paid";
        };

        String sql = "UPDATE leave_balance SET " + column + " = " + column + " - ? WHERE emp_id=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, days);
            ps.setString(2, empId);
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }
    public List<LeaveBalance> getTeamBalances(String managerId) {
        List<LeaveBalance> list = new ArrayList<>();

        String sql = """
        SELECT lb.*
        FROM leave_balance lb
        JOIN users u ON lb.emp_id = u.emp_id
        WHERE u.manager_id = ?
        ORDER BY lb.emp_id
    """;

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, managerId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new LeaveBalance(
                        rs.getString("emp_id"),
                        rs.getInt("casual"),
                        rs.getInt("sick"),
                        rs.getInt("paid")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

}
