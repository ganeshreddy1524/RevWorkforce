package RevWorkForce.util;



import java.sql.Connection;
import java.sql.PreparedStatement;

public class AuditLogger {

    public static void log(String action) {
        String sql = "INSERT INTO audit_logs(action) VALUES (?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, action);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
