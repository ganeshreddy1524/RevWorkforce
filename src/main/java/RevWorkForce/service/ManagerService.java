package RevWorkForce.service;

import RevWorkForce.model.*;
import RevWorkForce.repository.*;
import java.util.List;

public class ManagerService {

    private final UserRepository userRepo;
    private final LeaveRepository leaveRepo;
    private final LeaveBalanceRepository balanceRepo;
    private final PerformanceReviewRepository reviewRepo;
    private final GoalRepository goalRepo;
    private final AttendanceRepository attendanceRepo;

    // Default constructor (real usage)
    public ManagerService() {
        this.userRepo = new UserRepository();
        this.leaveRepo = new LeaveRepository();
        this.balanceRepo = new LeaveBalanceRepository();
        this.reviewRepo = new PerformanceReviewRepository();
        this.goalRepo = new GoalRepository();
        this.attendanceRepo = new AttendanceRepository();
    }

    // Constructor for testing (mock injection)
    public ManagerService(UserRepository userRepo,
                          LeaveRepository leaveRepo,
                          LeaveBalanceRepository balanceRepo,
                          PerformanceReviewRepository reviewRepo,
                          GoalRepository goalRepo,
                          AttendanceRepository attendanceRepo) {

        this.userRepo = userRepo;
        this.leaveRepo = leaveRepo;
        this.balanceRepo = balanceRepo;
        this.reviewRepo = reviewRepo;
        this.goalRepo = goalRepo;
        this.attendanceRepo = attendanceRepo;
    }

    public List<User> getTeamMembers(String managerId) {
        return userRepo.getUsersByManager(managerId);
    }

    public List<LeaveRequest> getTeamLeaveCalendar(String managerId) {
        return leaveRepo.getTeamLeaves(managerId);
    }

    public List<LeaveBalance> getTeamLeaveBalances(String managerId) {
        return balanceRepo.getTeamBalances(managerId);
    }

    public List<PerformanceReview> getTeamPerformanceDocs(String managerId) {
        return reviewRepo.getReviewsByManager(managerId);
    }

    public void rateEmployeePerformance(int reviewId, int rating, String comment) {
        reviewRepo.managerReview(reviewId, rating, comment);
    }

    public List<Goal> getTeamGoals(String managerId) {
        return goalRepo.getTeamGoals(managerId);
    }

    public List<TeamGoalStatus> getTeamGoalStatus(String managerId) {
        return goalRepo.getTeamGoalStats(managerId);
    }

    public List<User> getTeamHierarchy(String managerId) {
        return userRepo.getTeamHierarchy(managerId);
    }

    public TeamPerformanceSummary getTeamSummary(String managerId) {
        return reviewRepo.getTeamSummary(managerId);
    }

    public List<Attendance> getTeamAttendanceSummary(String managerId) {
        return attendanceRepo.getTeamAttendance(managerId);
    }

    public void rateByEmployee(String empId, int rating, String comment) {
        PerformanceReview review = reviewRepo.getLatestReviewByEmpId(empId);
        if (review == null) {
            System.out.println("No performance review found for employee: " + empId);
            return;
        }
        reviewRepo.managerReview(review.getId(), rating, comment);
    }
}
