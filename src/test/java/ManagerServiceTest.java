import RevWorkForce.model.*;
import RevWorkForce.repository.*;
import RevWorkForce.service.ManagerService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ManagerServiceTest {

    private UserRepository userRepo;
    private LeaveRepository leaveRepo;
    private LeaveBalanceRepository balanceRepo;
    private PerformanceReviewRepository reviewRepo;
    private GoalRepository goalRepo;
    private AttendanceRepository attendanceRepo;

    private ManagerService service;

    @BeforeEach
    void setup() {
        userRepo = mock(UserRepository.class);


        service = new ManagerService(userRepo, leaveRepo, balanceRepo, reviewRepo, goalRepo, attendanceRepo);
    }

    @Test
    void testGetTeamMembers() {
        User user = mock(User.class);
        when(userRepo.getUsersByManager("M001")).thenReturn(List.of(user));

        List<User> result = service.getTeamMembers("M001");

        assertEquals(1, result.size());
        verify(userRepo).getUsersByManager("M001");
    }


}
