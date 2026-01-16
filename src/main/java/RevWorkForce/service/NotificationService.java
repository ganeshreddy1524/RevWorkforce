package RevWorkForce.service;

import RevWorkForce.model.Notification;
import RevWorkForce.repository.NotificationRepository;
import java.util.List;

public class NotificationService {
    private final NotificationRepository repo = new NotificationRepository();

    public List<Notification> getNotifications(String empId) {
        return repo.getNotifications(empId);
    }

    public void markAsRead(int id) {
        repo.markAsRead(id);
    }
}
