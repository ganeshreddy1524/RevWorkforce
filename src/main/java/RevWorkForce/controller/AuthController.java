package RevWorkForce.controller;

import RevWorkForce.model.User;
import RevWorkForce.service.AuthService;
import RevWorkForce.util.InputUtil;

public class AuthController {

    private final AuthService authService = new AuthService();

    public void start() {
        while (true) {
            System.out.println("\n==== RevWorkforce Login ====");
            String empId = InputUtil.readString("Employee ID: ");
            String password = InputUtil.readString("Password: ");

            User user = authService.authenticate(empId, password);

            if (user == null) {
                System.out.println("Invalid credentials! Try again.");
                continue;
            }

            switch (user.getRole()) {
                case "EMPLOYEE" -> new EmployeeController(user).menu();
                case "MANAGER" -> new ManagerController(user).menu();
                case "ADMIN" -> new AdminController(user).menu();
            }
        }
    }
}
