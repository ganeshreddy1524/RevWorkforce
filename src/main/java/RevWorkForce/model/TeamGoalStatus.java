package RevWorkForce.model;

public class TeamGoalStatus {
    private String status;
    private int count;

    public TeamGoalStatus(String status, int count) {
        this.status = status;
        this.count = count;
    }

    public String getStatus() {
        return status;
    }

    public int getCount() {
        return count;
    }
}

