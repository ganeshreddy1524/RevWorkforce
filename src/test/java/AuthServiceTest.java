import RevWorkForce.model.User;
import RevWorkForce.repository.UserRepository;
import RevWorkForce.service.AuthService;
import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AuthServiceTest {

    @Test
    void testAuthenticateSuccess() {
        // mock repo
        UserRepository mockRepo = mock(UserRepository.class);
        AuthService service = new AuthService(mockRepo);

        // sample user
        User user = new User("E101", "John", "john@x.com", "IT", "DEV", null);

        // define behavior
        when(mockRepo.login("E101", "pass123")).thenReturn(user);

        // call service
        User result = service.authenticate("E101", "pass123");

        // verify result
        assertNotNull(result);
        assertEquals("E101", result.getEmpId());
        verify(mockRepo, times(1)).login("E101", "pass123");
    }

    @Test
    void testAuthenticateFailure() {
        UserRepository mockRepo = mock(UserRepository.class);
        AuthService service = new AuthService(mockRepo);

        when(mockRepo.login("E101", "wrong")).thenReturn(null);

        User result = service.authenticate("E101", "wrong");

        assertNull(result);
        verify(mockRepo, times(1)).login("E101", "wrong");
    }
}
