package RevWorkForce.model;


import java.sql.Date;

public class Goal {
    private int id;
    private String empId;
    private String description;
    private Date deadline;
    private String priority;
    private String metrics;
    private String status;

    public Goal(int id, String empId, String description, Date deadline, String priority, String metrics, String status) {
        this.id = id;
        this.empId = empId;
        this.description = description;
        this.deadline = deadline;
        this.priority = priority;
        this.metrics = metrics;
        this.status = status;
    }

    public int getId() { return id; }
    public String getEmpId() { return empId; }
    public String getDescription() { return description; }
    public Date getDeadline() { return deadline; }
    public String getPriority() { return priority; }
    public String getMetrics() { return metrics; }
    public String getStatus() { return status; }
}
