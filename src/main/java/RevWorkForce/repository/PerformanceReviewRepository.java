package RevWorkForce.repository;

import RevWorkForce.model.PerformanceReview;
import RevWorkForce.model.TeamPerformanceSummary;
import RevWorkForce.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PerformanceReviewRepository {

    // EMPLOYEE creates review
    public void insertReview(String empId, String deliverables, String accomplishments, int selfRating) {
        String sql = "INSERT INTO performance_reviews(emp_id, deliverables, accomplishments, self_rating) VALUES (?,?,?,?)";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, empId);
            ps.setString(2, deliverables);
            ps.setString(3, accomplishments);
            ps.setInt(4, selfRating);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // MANAGER views team reviews
    public List<PerformanceReview> getReviewsByManager(String managerId) {
        List<PerformanceReview> list = new ArrayList<>();

        String sql = """
            SELECT pr.*
            FROM performance_reviews pr
            JOIN users u ON pr.emp_id = u.emp_id
            WHERE u.manager_id = ?
            ORDER BY pr.created_at DESC
        """;

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, managerId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(mapRow(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // MANAGER rates and comments on review
    public void managerReview(int reviewId, int rating, String comment) {
        String sql = "UPDATE performance_reviews SET manager_rating=?, manager_comment=? WHERE id=?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, rating);
            ps.setString(2, comment);
            ps.setInt(3, reviewId);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // SUMMARY reporting
    public Object getPerformanceSummary(String managerId) {
        String sql = """
            SELECT AVG(manager_rating) AS avg_rating, COUNT(*) AS total_reviews
            FROM performance_reviews pr
            JOIN users u ON pr.emp_id=u.emp_id
            WHERE u.manager_id=?
        """;

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, managerId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return "Avg Rating: " + rs.getDouble("avg_rating")
                        + ", Total Reviews: " + rs.getInt("total_reviews");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return "No summary available";
    }

    // Helper method to convert ResultSet -> Model
    private PerformanceReview mapRow(ResultSet rs) throws SQLException {
        return new PerformanceReview(
                rs.getInt("id"),
                rs.getString("emp_id"),
                rs.getString("deliverables"),
                rs.getString("accomplishments"),
                rs.getInt("self_rating"),
                rs.getTimestamp("created_at")
        );
    }
    public TeamPerformanceSummary getTeamSummary(String managerId) {
        String sql = """
        SELECT 
            AVG(manager_rating) AS avg_rating,
            COUNT(*) AS total_reviews,
            SUM(manager_rating IS NULL) AS pending_reviews
        FROM performance_reviews pr
        JOIN users u ON pr.emp_id = u.emp_id
        WHERE u.manager_id = ?
    """;

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, managerId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new TeamPerformanceSummary(
                        rs.getDouble("avg_rating"),
                        rs.getInt("total_reviews"),
                        rs.getInt("pending_reviews")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        // default if no data
        return new TeamPerformanceSummary(0.0, 0, 0);
    }
    public PerformanceReview getLatestReviewByEmpId(String empId) {
        String sql = """
        SELECT *
        FROM performance_reviews
        WHERE emp_id = ?
        ORDER BY created_at DESC
        LIMIT 1
    """;

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, empId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new PerformanceReview(
                        rs.getInt("id"),
                        rs.getString("emp_id"),
                        rs.getString("deliverables"),
                        rs.getString("accomplishments"),
                        rs.getInt("self_rating"),
                        rs.getTimestamp("created_at")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }



}
