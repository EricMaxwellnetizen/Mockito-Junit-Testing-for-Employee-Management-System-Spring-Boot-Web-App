package com.htc.ems.serviceImpl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.time.Duration;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.htc.ems.dao.Allocationdao;
import com.htc.ems.dto.AllocationInput;
import com.htc.ems.exceptions.AllocationNotFoundException;
import com.htc.ems.model.Allocation;
import com.htc.ems.model.Employee;
import com.htc.ems.model.Training;
import com.htc.ems.service.AllocationService;
import com.htc.ems.service.EmployeeService;
import com.htc.ems.service.TrainingService;

@ExtendWith(MockitoExtension.class)
class AllocationServiceImplTest {

    @Mock
    private Allocationdao dao;

    @Mock
    private EmployeeService empService;

    @Mock
    private TrainingService trainingService;

    private AllocationService service;

    private Training training;
    private Employee employee;

    @BeforeEach
    void setUp() {
        service = new AllocationServiceImpl();

        injectMock(service, "dao", dao);
        injectMock(service, "empService", empService);
        injectMock(service, "trainingService", trainingService);

        training = new Training();
        training.setId("T1");

        employee = new Employee();
        employee.setId("E1");
    }

    @Test
    void createAllocation_success() {
        AllocationInput input =
                new AllocationInput("A1", "T1", "E1", "Completed", 90, "Good");

        when(trainingService.getTrainingById("T1")).thenReturn(training);
        when(empService.getEmpById("E1")).thenReturn(employee);
        when(dao.addAllocation(any(Allocation.class))).thenReturn(true);

        boolean result = service.createAllocation(input);

        assertTrue(result);
        verify(dao, times(1)).addAllocation(any(Allocation.class));
        
    }

    @Test
    void createAllocation_daoFailure() {
        AllocationInput input =
                new AllocationInput("A1", "T1", "E1", "Completed", 80, "OK");

        when(trainingService.getTrainingById("T1")).thenReturn(training);
        when(empService.getEmpById("E1")).thenReturn(employee);
        when(dao.addAllocation(any())).thenReturn(false);

        assertFalse(service.createAllocation(input));
    }
 

    @Test
    void getAllAllocations_success() {
        when(dao.getAllAllocations())
                .thenReturn(Arrays.asList(new Allocation(), new Allocation()));

        List<Allocation> result = service.getAllAllocations();

        assertNotNull(result);
        assertEquals(2, result.size());
    }

    @Test
    void getAllAllocations_emptyList_returnsNull() {
        when(dao.getAllAllocations()).thenReturn(Collections.emptyList());
        
        assertTrue(service.getAllAllocations().isEmpty());
        //assertNull();
    }


    @Test
    void getAllocationById_success() throws Exception {
        Allocation allocation = new Allocation();
        allocation.setId("A1");

        when(dao.getAllocationById("A1")).thenReturn(allocation);

        Allocation result = service.getAllocationById("A1");

        assertNotNull(result);
        assertEquals("A1", result.getId());
    }

    @Test
    void getAllocationById_exception_returnsNull() throws Exception {
        when(dao.getAllocationById("A1"))
                .thenThrow(new AllocationNotFoundException("Not Found"));

        Allocation result = service.getAllocationById("A1");

        assertNull(result);
        //assertThrows(AllocationNotFoundException.class, () -> service.getAllocationById("A1"));
    }

    // ----------------------------------------------------
    // updateAllocation()
    // ----------------------------------------------------

    @Test
    void updateAllocation_success() throws Exception {
        Allocation allocation = new Allocation();
        allocation.setId("A1");

        when(dao.updateAllocation(allocation)).thenReturn(true);

        assertTrue(service.updateAllocation(allocation));
    }

    @Test
    void updateAllocation_exception_returnsFalse() throws Exception {
        Allocation allocation = new Allocation();

        when(dao.updateAllocation(allocation))
                .thenThrow(new AllocationNotFoundException("Error"));

        assertFalse(service.updateAllocation(allocation));
    }

    // ----------------------------------------------------
    // removeAllocation()
    // ----------------------------------------------------

    @Test
    void removeAllocation_success() throws Exception {
        when(dao.removeAllocation("A1")).thenReturn(true);

        assertTrue(service.removeAllocation("A1"));
    }

    @Test
    void removeAllocation_exception_returnsFalse() throws Exception {
        when(dao.removeAllocation("A1"))
                .thenThrow(new AllocationNotFoundException("Error"));

        assertFalse(service.removeAllocation("A1"));
    }

    // ----------------------------------------------------
    // Timeout Test
    // ----------------------------------------------------

    @Test
    void createAllocation_timeout() {
        AllocationInput input =
                new AllocationInput("A1", "T1", "E1", "Completed", 95, "Fast");

        when(trainingService.getTrainingById(anyString())).thenReturn(training);
        when(empService.getEmpById(anyString())).thenReturn(employee);
        when(dao.addAllocation(any())).thenReturn(true);

        assertTimeout(Duration.ofMillis(200),
                () -> service.createAllocation(input));
    }

    // ----------------------------------------------------
    // Parameterized Test
    // ----------------------------------------------------

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 50, 99, 100})
    void createAllocation_parameterizedScores(int score) {
        AllocationInput input =
                new AllocationInput("A1", "T1", "E1", "Completed", score, "Test");

        when(trainingService.getTrainingById(anyString())).thenReturn(training);
        when(empService.getEmpById(anyString())).thenReturn(employee);
        when(dao.addAllocation(any())).thenReturn(true);

        assertTrue(service.createAllocation(input));
    }
    
    private static void injectMock(Object target, String fieldName, Object mock) {
        try {
            java.lang.reflect.Field field =
                    target.getClass().getDeclaredField(fieldName);
            field.setAccessible(true);
            field.set(target, mock);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
