package RevWorkForce.model;

public class User {
    private String empId;
    private String name;
    private String email;
    private String department;
    private String role;

    public User(String empId, String name, String email, String department, String role) {
        this.empId = empId;
        this.name = name;
        this.email = email;
        this.department = department;
        this.role = role;
    }

    public String getEmpId() { return empId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getDepartment() { return department; }
    public String getRole() { return role; }
}
