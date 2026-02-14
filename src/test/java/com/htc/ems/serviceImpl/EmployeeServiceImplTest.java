package com.htc.ems.serviceImpl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.time.Duration;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.htc.ems.dao.Employeedao;
import com.htc.ems.exceptions.EmployeeNotFoundException;
import com.htc.ems.model.Employee;
import com.htc.ems.model.Skill;

class EmployeeServiceImplTest {

    private EmployeeServiceImpl service;

    @Mock
    private Employeedao dao;

    private AutoCloseable closeable;

    @BeforeEach
    void setUp() {
        closeable = MockitoAnnotations.openMocks(this);

        // construct service with mocked DAO to avoid reflection
        service = new EmployeeServiceImpl(dao);

    }

    @AfterEach
    void tearDown() throws Exception {
        closeable.close();
    }


    @Test
    void addEmployee_success() {
        Employee emp = sampleEmployee();

        when(dao.addEmployee(emp)).thenReturn(true);

        assertTrue(service.addEmployee(emp));
        verify(dao).addEmployee(emp);
    }

    @Test
    void getEmployeeById_success() throws Exception {
        Employee emp = sampleEmployee();
        when(dao.fetchEmpById("E1")).thenReturn(emp);

        Employee result = service.getEmpById("E1");

        assertNotNull(result);
        assertEquals("E1", result.getId());
    }

    @Test
    void getAllEmployees_success() {
        when(dao.fetchAllEmployee()).thenReturn(List.of(sampleEmployee()));

        List<Employee> list = service.getAllEmployee();

        assertEquals(1, list.size());
    }

    // --------------------------------------------------
    // FAILURE & EXCEPTION CASES
    // --------------------------------------------------

    @Test
    void getEmployeeById_notFound() throws Exception {
        when(dao.fetchEmpById("E404"))
                .thenThrow(new EmployeeNotFoundException("Not found"));

        Employee result = service.getEmpById("E404");

        assertNull(result);
    }

    @Test
    void removeEmployee_success() throws Exception {
        when(dao.removeEmployee("E1")).thenReturn(true);

        assertTrue(service.removeEmployee("E1"));
    }

    @Test
    void removeEmployee_failure() throws Exception {
        when(dao.removeEmployee("E1")).thenReturn(false);

        assertFalse(service.removeEmployee("E1"));
    }

    @Test
    void updateEmployee_success() throws Exception {
        Employee emp = sampleEmployee();
        when(dao.updateEmployee(emp)).thenReturn(true);

        assertTrue(service.updateEmployee(emp));
    }

    @Test
    void updateEmployee_exception() throws Exception {
        Employee emp = sampleEmployee();
        when(dao.updateEmployee(emp))
                .thenThrow(new EmployeeNotFoundException("Not found"));

        assertFalse(service.updateEmployee(emp));
    }

    // --------------------------------------------------
    // NULL & EDGE CASES
    // --------------------------------------------------

    @Test
    void addEmployee_nullEmployee() {
        assertFalse(service.addEmployee(null));
    }

    @Test
    void getEmployeeById_nullId() {
        assertNull(service.getEmpById(null));
    }

    @ParameterizedTest
    @MethodSource("invalidEmployees")
    void addEmployee_invalid(Employee emp) {
        assertFalse(service.addEmployee(emp));
    }

    static Stream<Arguments> invalidEmployees() {
        return Stream.of(
                Arguments.of(new Employee()),
                Arguments.of(new Employee(null, "A", LocalDate.now(), "Dev", "IT")),
                Arguments.of(new Employee("E1", null, LocalDate.now(), "Dev", "IT"))
        );
    }

    // --------------------------------------------------
    // TIMEOUT SAFETY
    // --------------------------------------------------

    @Test
    @Timeout(1)
    void getAllEmployees_timeoutSafe() {
        when(dao.fetchAllEmployee()).thenAnswer(i -> {
            Thread.sleep(250);
            return List.of(sampleEmployee());
        });

        assertTimeoutPreemptively(Duration.ofSeconds(1), () ->
                service.getAllEmployee()
        );
    }

    // --------------------------------------------------
    // TEST DATA
    // --------------------------------------------------

    private Employee sampleEmployee() {
        Employee emp = new Employee(
                "E1",
                "John",
                LocalDate.of(2020, 1, 1),
                "Developer",
                "IT"
        );
        emp.setSkills(List.of(new Skill("S1", "Java")));
        return emp;
    }
}