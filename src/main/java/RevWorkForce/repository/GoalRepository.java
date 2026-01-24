package RevWorkForce.repository;

import RevWorkForce.model.Goal;
import RevWorkForce.model.TeamGoalStatus;
import RevWorkForce.util.DBUtil;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class GoalRepository {

    // INSERT NEW GOAL
    public void insertGoal(String empId, String description, Date deadline, String priority, String metrics) {
        String sql = "INSERT INTO employee_goals(emp_id, description, deadline, priority, metrics) VALUES (?,?,?,?,?)";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, empId);
            ps.setString(2, description);
            ps.setDate(3, deadline);
            ps.setString(4, priority);
            ps.setString(5, metrics);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // FETCH GOALS OF THE EMPLOYEE
    public List<Goal> getGoals(String empId) {
        List<Goal> list = new ArrayList<>();
        String sql = "SELECT * FROM employee_goals WHERE emp_id=? ORDER BY deadline ASC";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, empId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new Goal(
                        rs.getInt("id"),
                        rs.getString("emp_id"),
                        rs.getString("description"),
                        rs.getDate("deadline"),
                        rs.getString("priority"),
                        rs.getString("metrics"),
                        rs.getString("status")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // UPDATE GOAL STATUS (NOT_STARTED / IN_PROGRESS / COMPLETED)
    public void updateGoalStatus(int goalId, String status) {
        String sql = "UPDATE employee_goals SET status=? WHERE id=?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, goalId);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    // Manager: view goals of direct reportees only
    public List<Goal> getTeamGoals(String managerId) {
        List<Goal> list = new ArrayList<>();

        String sql = """
        SELECT g.*
        FROM goals g
        JOIN users u ON g.emp_id = u.emp_id
        WHERE u.manager_id = ?
        ORDER BY g.deadline
    """;

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, managerId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new Goal(
                        rs.getInt("id"),
                        rs.getString("emp_id"),
                        rs.getString("description"),
                        rs.getDate("deadline"),
                        rs.getString("priority"),
                        rs.getString("success_metrics"),
                        rs.getString("status")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    public List<TeamGoalStatus> getTeamGoalStats(String managerId) {
        List<TeamGoalStatus> list = new ArrayList<>();

        String sql = """
        SELECT g.status, COUNT(*) AS count
        FROM goals g
        JOIN users u ON g.emp_id = u.emp_id
        WHERE u.manager_id = ?
        GROUP BY g.status
    """;

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, managerId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new TeamGoalStatus(
                        rs.getString("status"),
                        rs.getInt("count")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }


}
