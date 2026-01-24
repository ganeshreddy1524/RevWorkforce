import RevWorkForce.model.EmployeeProfile;

import RevWorkForce.repository.EmployeeProfileRepository;
import RevWorkForce.repository.GoalRepository;
import RevWorkForce.repository.PerformanceReviewRepository;
import RevWorkForce.repository.UserRepository;
import RevWorkForce.service.EmployeeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;



import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EmployeeServiceTest {

    private EmployeeProfileRepository profileRepo;
    private UserRepository userRepo;
    private PerformanceReviewRepository reviewRepo;
    private GoalRepository goalRepo;

    private EmployeeService service;

    @BeforeEach
    void setup() {
        profileRepo = mock(EmployeeProfileRepository.class);
        userRepo = mock(UserRepository.class);
        reviewRepo = mock(PerformanceReviewRepository.class);
        goalRepo = mock(GoalRepository.class);

        service = new EmployeeService(profileRepo, userRepo, reviewRepo, goalRepo);
    }

    @Test
    void testGetProfile() {
        EmployeeProfile profile = new EmployeeProfile(
                "E101",
                "9999999999",
                "Hyderabad",
                "9876543210",
                "M001"
        );

        when(profileRepo.getProfile("E101")).thenReturn(profile);

        EmployeeProfile result = service.getProfile("E101");

        assertNotNull(result);
        assertEquals("E101", result.getEmpId());
        assertEquals("9999999999", result.getPhone());
        assertEquals("Hyderabad", result.getAddress());
        assertEquals("9876543210", result.getEmergencyContact());
        assertEquals("M001", result.getManagerId());

        verify(profileRepo, times(1)).getProfile("E101");
    }



}
