package RevWorkForce.service;

import RevWorkForce.model.User;
import RevWorkForce.repository.UserRepository;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class AuthService {

    private static final Logger logger = LogManager.getLogger(AuthService.class);

    private final UserRepository repo;

    public AuthService() {
        this.repo = new UserRepository(); // default behavior
    }

    // constructor for testing
    public AuthService(UserRepository repo) {
        this.repo = repo;
    }

    public User authenticate(String empId, String password) {
        logger.info("Authentication attempt for empId: {}", empId);

        User user = repo.login(empId, password);

        if (user != null) {
            logger.info("Authentication successful for empId: {}", empId);
        } else {
            logger.warn("Authentication failed for empId: {}", empId);
        }

        return user;
    }
}
