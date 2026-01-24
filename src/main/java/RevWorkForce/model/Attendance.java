package RevWorkForce.model;

import java.sql.Date;

public class Attendance {
    private int id;
    private String empId;
    private Date date;
    private String status;

    public Attendance(int id, String empId, Date date, String status) {
        this.id = id;
        this.empId = empId;
        this.date = date;
        this.status = status;
    }

    public int getId() { return id; }
    public String getEmpId() { return empId; }
    public Date getDate() { return date; }
    public String getStatus() { return status; }
}
