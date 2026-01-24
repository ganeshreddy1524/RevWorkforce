package RevWorkForce.service;

import RevWorkForce.model.LeaveRequest;
import RevWorkForce.repository.LeaveManagerRepository;
import RevWorkForce.repository.NotificationRepository;
import java.util.List;

public class LeaveManagerService {

    private final LeaveManagerRepository repo = new LeaveManagerRepository();
    private final NotificationRepository notifyRepo = new NotificationRepository();

    public List<LeaveRequest> getPendingTeamRequests(String managerId) {
        return repo.getTeamPendingRequests(managerId);
    }

    public void approve(int requestId, String empId, String comment) {
        repo.updateStatus(requestId, "APPROVED", comment);
        notifyRepo.addNotification(empId,
                "Your leave request was APPROVED. Comment: " + comment);
    }

    public void reject(int requestId, String empId, String comment) {
        repo.updateStatus(requestId, "REJECTED", comment);
        notifyRepo.addNotification(empId,
                "Your leave request was REJECTED. Comment: " + comment);
    }
}
