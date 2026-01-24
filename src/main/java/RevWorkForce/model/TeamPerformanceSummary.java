package RevWorkForce.model;

public class TeamPerformanceSummary {
    private double averageRating;
    private int totalReviews;
    private int pendingReviews;

    public TeamPerformanceSummary(double averageRating, int totalReviews, int pendingReviews) {
        this.averageRating = averageRating;
        this.totalReviews = totalReviews;
        this.pendingReviews = pendingReviews;
    }

    public double getAverageRating() {
        return averageRating;
    }

    public int getTotalReviews() {
        return totalReviews;
    }

    public int getPendingReviews() {
        return pendingReviews;
    }
}
