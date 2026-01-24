package RevWorkForce.model;

import java.sql.Timestamp;

public class PerformanceReview {
    private int id;
    private String empId;
    private String deliverables;
    private String accomplishments;
    private int selfRating;
    private Timestamp createdAt;

    public PerformanceReview(int id, String empId, String deliverables, String accomplishments, int selfRating, Timestamp createdAt) {
        this.id = id;
        this.empId = empId;
        this.deliverables = deliverables;
        this.accomplishments = accomplishments;
        this.selfRating = selfRating;
        this.createdAt = createdAt;
    }

    // getters
    public int getId() { return id; }
    public String getEmpId() { return empId; }
    public String getDeliverables() { return deliverables; }
    public String getAccomplishments() { return accomplishments; }
    public int getSelfRating() { return selfRating; }
    public Timestamp getCreatedAt() { return createdAt; }
}
