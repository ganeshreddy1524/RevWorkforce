package RevWorkForce.model;

public class Employee {
    private String empId;
    private String name;
    private String email;
    private String department;
    private String designation;
    private String status;

    public Employee(String empId, String name, String email,
                    String department, String designation, String status) {
        this.empId = empId;
        this.name = name;
        this.email = email;
        this.department = department;
        this.designation = designation;
        this.status = status;
    }

    public String getEmpId() { return empId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getDepartment() { return department; }
    public String getDesignation() { return designation; }
    public String getStatus() { return status; }
}
