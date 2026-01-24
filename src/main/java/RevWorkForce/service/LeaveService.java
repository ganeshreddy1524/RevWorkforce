package RevWorkForce.service;

import RevWorkForce.model.LeaveBalance;
import RevWorkForce.model.LeaveRequest;
import RevWorkForce.repository.HolidayRepository;
import RevWorkForce.repository.LeaveBalanceRepository;
import RevWorkForce.repository.LeaveRepository;

import java.sql.Date;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class LeaveService {

    private final LeaveRepository repo = new LeaveRepository();
    private final LeaveBalanceRepository balanceRepo = new LeaveBalanceRepository();
    private final HolidayRepository holidayRepo = new HolidayRepository();

    // UPDATED apply with validation + deduction
    public String apply(String empId, String type, Date start, Date end, String reason) {

        // Validate date range
        if (end.before(start)) {
            return "Error: End date cannot be before start date.";
        }

        // Calculate number of days inclusive
        long days = ChronoUnit.DAYS.between(start.toLocalDate(), end.toLocalDate()) + 1;

        // Fetch balance
        LeaveBalance bal = balanceRepo.getBalance(empId);
        if (bal == null) {
            return "Error: Leave balance not found!";
        }

        // Check available balance based on type
        int available = switch (type) {
            case "CASUAL" -> bal.getCasual();
            case "SICK" -> bal.getSick();
            default -> bal.getPaid();
        };

        if (days > available) {
            return "Error: Insufficient " + type + " leave balance! (" + available + " left)";
        }

        // Apply leave
        repo.applyLeave(empId, type, start, end, reason);

        // Deduct balance
        balanceRepo.deduct(empId, type, (int) days);

        return "Leave Applied Successfully for " + days + " day(s)!";
    }

    // Existing - keep as-is
    public List<LeaveRequest> history(String empId) {
        return repo.getLeaveHistory(empId);
    }

    // Existing - keep as-is
    public void cancel(int id) {
        repo.cancelLeave(id);
    }

    // NEW: View Leave Balance
    public LeaveBalance getBalance(String empId) {
        return balanceRepo.getBalance(empId);
    }

    // NEW: View Holidays
    public List<String> holidays() {
        return holidayRepo.getAll();
    }
}
