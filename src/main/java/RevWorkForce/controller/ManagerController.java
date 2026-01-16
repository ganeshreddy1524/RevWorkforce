package RevWorkForce.controller;

import RevWorkForce.model.User;
import RevWorkForce.util.InputUtil;

public class ManagerController {
    private User user;

    public ManagerController(User user) {
        this.user = user;
    }

    public void menu() {
        boolean running = true;
        while (running) {
            System.out.println("\n==== Manager Menu ====");
            System.out.println("Welcome, " + user.getName());
            System.out.println("1. Logout");

            int choice = InputUtil.readInt("Select: ");
            if (choice == 1) {
                System.out.println("Logged out successfully.");
                running = false;
            }
        }
    }
}
