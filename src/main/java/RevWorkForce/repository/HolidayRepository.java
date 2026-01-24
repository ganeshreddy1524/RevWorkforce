package RevWorkForce.repository;

import RevWorkForce.util.DBUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HolidayRepository {

    public List<String> getAll() {
        List<String> list = new ArrayList<>();
        String sql = "SELECT * FROM holidays ORDER BY holiday_date";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(rs.getDate("holiday_date") + " - " + rs.getString("name"));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }
}

