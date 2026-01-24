package RevWorkForce.model;

import java.sql.Date;
import java.sql.Timestamp;

public class LeaveRequest {

    private int id;
    private String empId;
    private String leaveType;
    private Date startDate;
    private Date endDate;
    private String reason;
    private String status;
    private Timestamp appliedOn;
    private String managerComment;

    public LeaveRequest(int id, String empId, String leaveType, Date startDate, Date endDate,
                        String reason, String status, Timestamp appliedOn, String managerComment) {
        this.id = id;
        this.empId = empId;
        this.leaveType = leaveType;
        this.startDate = startDate;
        this.endDate = endDate;
        this.reason = reason;
        this.status = status;
        this.appliedOn = appliedOn;
        this.managerComment = managerComment;
    }

    // getters


    public int getId() {
        return id;
    }

    public String getEmpId() {
        return empId;
    }

    public String getLeaveType() {
        return leaveType;
    }

    public Date getStartDate() {
        return startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public String getReason() {
        return reason;
    }

    public String getStatus() {
        return status;
    }

    public Timestamp getAppliedOn() {
        return appliedOn;
    }

    public String getManagerComment() {
        return managerComment;
    }
}
