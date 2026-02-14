package com.htc.ems.serviceImpl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.Duration;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.htc.ems.dao.Trainingdao;
import com.htc.ems.exceptions.TrainingNotFoundException;
import com.htc.ems.model.Employee;
import com.htc.ems.model.Skill;
import com.htc.ems.model.Training;
import com.htc.ems.dto.TrainingInput;
import com.htc.ems.service.EmployeeService;
import com.htc.ems.service.SkillService;

@ExtendWith(MockitoExtension.class)
class TrainingServiceImplTest {

    @Mock
    private Trainingdao dao;

    @Mock
    private EmployeeService employeeService;

    @Mock
    private SkillService skillService;

    private TrainingServiceImpl service;

    @BeforeEach
    void setUp() throws Exception {
        service = new TrainingServiceImpl(dao, employeeService, skillService);
    }

    @Test
    void createTraining_success() throws SQLException {
        TrainingInput ti = new TrainingInput("T1", "Desc", LocalDate.now(), LocalDate.now().plusDays(1), "R1", "TR1", "S1");
        Employee req = new Employee(); req.setId("R1");
        Employee tr = new Employee(); tr.setId("TR1");
        Skill sk = new Skill("S1", "Java");

        when(employeeService.getEmpById("TR1")).thenReturn(tr);
        when(employeeService.getEmpById("R1")).thenReturn(req);
        when(skillService.getskillById("S1")).thenReturn(sk);
        when(dao.addTraining(any(Training.class))).thenReturn(true);

        boolean res = service.createTraining(ti);
        assertTrue(res);
        verify(dao).addTraining(any(Training.class));
    }

    @Test
    void createTraining_sqlException_handled() throws Exception {
        TrainingInput ti = new TrainingInput("T2", "Desc", LocalDate.now(), LocalDate.now().plusDays(1), "R1", "TR1", "S1");
        Employee req = new Employee(); req.setId("R1");
        Employee tr = new Employee(); tr.setId("TR1");
        Skill sk = new Skill("S1", "Java");

        when(employeeService.getEmpById("TR1")).thenReturn(tr);
        when(employeeService.getEmpById("R1")).thenReturn(req);
        when(skillService.getskillById("S1")).thenReturn(sk);

        // Make dao.addTraining throw SQLException to simulate DB failure
        when(dao.addTraining(any())).thenThrow(new RuntimeException(new SQLException("fail")));

        // service catches exceptions and returns false
        assertFalse(service.createTraining(ti));
    }

    @Test
    void getAllTrainings_success() {
        when(dao.fetchAllTraining()).thenReturn(List.of(new Training("T1","D",LocalDate.now(),LocalDate.now().plusDays(1), null, new Employee(), new Skill())));
        List<Training> list = service.getAllTrainings();
        assertNotNull(list);
        assertEquals(1, list.size());
    }

    @Test
    void getAllTrainings_emptyList() {
        when(dao.fetchAllTraining()).thenReturn(List.of());
        List<Training> list = service.getAllTrainings();
        assertNotNull(list);
        assertTrue(list.isEmpty());
    }

    @Test
    void getTrainingById_success() throws Exception {
        Training t = new Training();
        t.setId("T1");
        when(dao.fetchTrainingById("T1")).thenReturn(t);
        var res = service.getTrainingById("T1");
        assertNotNull(res);
        assertEquals("T1", res.getId());
    }

    @Test
    void getTrainingById_notFound() throws Exception {
        when(dao.fetchTrainingById("X")).thenThrow(new TrainingNotFoundException("notfound"));
        assertNull(service.getTrainingById("X"));
    }

    @Test
    void updateTraining_success() throws Exception {
        Training t = new Training(); t.setId("T1");
        when(dao.updateTraining(t)).thenReturn(true);
        assertTrue(service.updateTraining(t));
    }

    @Test
    void updateTraining_exception_returnsFalse() throws Exception {
        Training t = new Training();
        when(dao.updateTraining(any())).thenThrow(new TrainingNotFoundException("err"));
        assertFalse(service.updateTraining(t));
    }

    @Test
    void removeTraining_success() throws Exception {
        when(dao.removeTraining("T1")).thenReturn(true);
        assertTrue(service.removeTraining("T1"));
    }

    @Test
    void removeTraining_exception_returnsFalse() throws Exception {
        when(dao.removeTraining("T1")).thenThrow(new TrainingNotFoundException("err"));
        assertFalse(service.removeTraining("T1"));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 50, 99, 100})
    void createTraining_parameterizedScores(int s) throws Exception {
        TrainingInput ti = new TrainingInput("T1", "D", LocalDate.now(), LocalDate.now().plusDays(1), "R1", "TR1", "S1");
        Employee req = new Employee(); req.setId("R1");
        Employee tr = new Employee(); tr.setId("TR1");
        Skill sk = new Skill("S1", "Java");

        when(employeeService.getEmpById("TR1")).thenReturn(tr);
        when(employeeService.getEmpById("R1")).thenReturn(req);
        when(skillService.getskillById("S1")).thenReturn(sk);
        when(dao.addTraining(any())).thenReturn(true);
        assertTrue(service.createTraining(ti));
    }

    @Test
    @Timeout(1)
    void createTraining_timeout() throws Exception {
        TrainingInput ti = new TrainingInput("T1", "D", LocalDate.now(), LocalDate.now().plusDays(1), "R1", "TR1", "S1");
        Employee req = new Employee(); req.setId("R1");
        Employee tr = new Employee(); tr.setId("TR1");
        Skill sk = new Skill("S1", "Java");

        when(employeeService.getEmpById("TR1")).thenReturn(tr);
        when(employeeService.getEmpById("R1")).thenReturn(req);
        when(skillService.getskillById("S1")).thenReturn(sk);

        when(dao.addTraining(any())).thenAnswer(inv -> {
            Thread.sleep(50);
            return true;
        });
        assertTrue(service.createTraining(ti));
    }
}