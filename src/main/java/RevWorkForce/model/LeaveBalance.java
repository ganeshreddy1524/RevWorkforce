package RevWorkForce.model;

public class LeaveBalance {
    private String empId;
    private int casual;
    private int sick;
    private int paid;

    public LeaveBalance(String empId, int casual, int sick, int paid) {
        this.empId = empId;
        this.casual = casual;
        this.sick = sick;
        this.paid = paid;
    }

    public String getEmpId() { return empId; }
    public int getCasual() { return casual; }
    public int getSick() { return sick; }
    public int getPaid() { return paid; }
}
