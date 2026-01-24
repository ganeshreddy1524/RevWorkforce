import RevWorkForce.model.Employee;
import RevWorkForce.repository.AdminRepository;
import RevWorkForce.service.AdminService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AdminServiceTest {

    private AdminRepository repo;
    private AdminService service;

    @BeforeEach
    void setup() {
        repo = mock(AdminRepository.class);
        service = new AdminService(repo);
    }

    @Test
    void testAddEmployee_WhenExists() {
        Employee emp = mock(Employee.class);
        when(emp.getEmpId()).thenReturn("E001");
        when(repo.exists("E001")).thenReturn(true);

        String result = service.addEmployee(emp, "pass", "EMPLOYEE", "M001");

        assertEquals("Error: Employee ID already exists!", result);
        verify(repo, never()).insertEmployee(any(), any(), any(), any());
        verify(repo, never()).createLeaveBalance(any());
    }

}