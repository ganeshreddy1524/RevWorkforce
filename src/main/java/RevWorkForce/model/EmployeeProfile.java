package RevWorkForce.model;



public class EmployeeProfile {
    private String empId;
    private String phone;
    private String address;
    private String emergencyContact;
    private String managerId;

    public EmployeeProfile(String empId, String phone, String address, String emergencyContact, String managerId) {
        this.empId = empId;
        this.phone = phone;
        this.address = address;
        this.emergencyContact = emergencyContact;
        this.managerId = managerId;
    }

    public String getEmpId() { return empId; }
    public String getPhone() { return phone; }
    public String getAddress() { return address; }
    public String getEmergencyContact() { return emergencyContact; }
    public String getManagerId() { return managerId; }

    public void setPhone(String phone) { this.phone = phone; }
    public void setAddress(String address) { this.address = address; }
    public void setEmergencyContact(String emergencyContact) { this.emergencyContact = emergencyContact; }
}

