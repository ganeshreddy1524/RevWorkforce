package RevWorkForce.service;

import RevWorkForce.model.User;
import RevWorkForce.repository.UserRepository;

public class AuthService {
    private final UserRepository repo = new UserRepository();

    public User authenticate(String empId, String password) {
        return repo.login(empId, password);
    }
}
