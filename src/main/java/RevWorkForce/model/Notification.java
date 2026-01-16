package RevWorkForce.model;



import java.sql.Timestamp;

public class Notification {
    private int id;
    private String empId;
    private String message;
    private boolean isRead;
    private Timestamp createdAt;

    public Notification(int id, String empId, String message, boolean isRead, Timestamp createdAt) {
        this.id = id;
        this.empId = empId;
        this.message = message;
        this.isRead = isRead;
        this.createdAt = createdAt;
    }

    public int getId() { return id; }
    public String getEmpId() { return empId; }
    public String getMessage() { return message; }
    public boolean isRead() { return isRead; }
    public Timestamp getCreatedAt() { return createdAt; }
}
