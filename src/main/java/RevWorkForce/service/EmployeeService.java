package RevWorkForce.service;

import RevWorkForce.model.*;
import RevWorkForce.repository.*;
import java.sql.Date;
import java.util.List;

public class EmployeeService {

    private final EmployeeProfileRepository profileRepo;
    private final UserRepository userRepo;
    private final PerformanceReviewRepository reviewRepo;
    private final GoalRepository goalRepo;

    // default constructor
    public EmployeeService() {
        this.profileRepo = new EmployeeProfileRepository();
        this.userRepo = new UserRepository();
        this.reviewRepo = new PerformanceReviewRepository();
        this.goalRepo = new GoalRepository();
    }

    // constructor for testing
    public EmployeeService(EmployeeProfileRepository profileRepo,
                           UserRepository userRepo,
                           PerformanceReviewRepository reviewRepo,
                           GoalRepository goalRepo) {
        this.profileRepo = profileRepo;
        this.userRepo = userRepo;
        this.reviewRepo = reviewRepo;
        this.goalRepo = goalRepo;
    }

    public EmployeeProfile getProfile(String empId) {
        return profileRepo.getProfile(empId);
    }

    public void updateProfile(EmployeeProfile profile) {
        profileRepo.updateProfile(profile);
    }

    public List<User> getDirectory() {
        return userRepo.getAllEmployees();
    }

    public User getManager(String empId) {
        return userRepo.getManager(empId);
    }

    public void createReview(String empId, String deliverables, String accomplishments, int rating) {
        reviewRepo.insertReview(empId, deliverables, accomplishments, rating);
    }

    public List<Goal> getGoals(String empId) {
        return goalRepo.getGoals(empId);
    }

    public void addGoal(String empId, String description, Date deadline, String priority, String metrics) {
        goalRepo.insertGoal(empId, description, deadline, priority, metrics);
    }
}
