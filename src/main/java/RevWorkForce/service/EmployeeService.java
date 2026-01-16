package RevWorkForce.service;

import RevWorkForce.model.*;
import RevWorkForce.repository.*;
import java.util.List;

public class EmployeeService {
    private final EmployeeProfileRepository profileRepo = new EmployeeProfileRepository();
    private final UserRepository userRepo = new UserRepository();

    public EmployeeProfile getProfile(String empId) {
        return profileRepo.getProfile(empId);
    }

    public void updateProfile(EmployeeProfile profile) {
        profileRepo.updateProfile(profile);
    }

    public List<User> getDirectory() {
        return userRepo.getAllEmployees();
    }
}
