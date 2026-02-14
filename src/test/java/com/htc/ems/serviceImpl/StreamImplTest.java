package com.htc.ems.serviceImpl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.htc.ems.model.Allocation;
import com.htc.ems.model.Employee;
import com.htc.ems.model.Skill;
import com.htc.ems.model.Training;
import com.htc.ems.service.AllocationService;
import com.htc.ems.service.EmployeeService;
import com.htc.ems.service.TrainingService;
import com.htc.ems.serviceImpl.StreamImpl;

@ExtendWith(MockitoExtension.class)
class StreamImplTest {

    @Mock
    EmployeeService employeeService;

    @Mock
    TrainingService trainingService;

    @Mock
    AllocationService allocationService;

    @InjectMocks
    StreamImpl streamService;

    Employee emp1, emp2, trainer;
    Skill skill;
    Training trainingFeb, trainingOther;
    Allocation alloc1, alloc2;

    @BeforeEach
    void setup() {
        emp1 = new Employee("E1", "John", null, null, null);
        emp2 = new Employee("E2", "Mary", null, null, null);
        trainer = new Employee("T1", "Trainer", null, null, null);

        skill = new Skill("S1", "Java");

        trainingFeb = new Training(
                "TR1",
                "Java Training",
                LocalDate.of(2023, Month.FEBRUARY, 10),
                LocalDate.of(2023, Month.FEBRUARY, 20),
                null,
                trainer,
                skill
        );

        trainingOther = new Training(
                "TR2",
                "Other Training",
                LocalDate.of(2023, Month.MARCH, 10),
                LocalDate.of(2023, Month.MARCH, 20),
                null,
                trainer,
                skill
        );

        alloc1 = new Allocation("A1", trainingFeb, emp1, "Completed", 90, "Good");
        alloc2 = new Allocation("A2", trainingFeb, emp2, "Completed", 80, "Average");
    }

    // II. getTrainingBySkillInFeb
    @Test
    void getTrainingBySkillInFeb_success() {
        when(trainingService.getAllTrainings())
                .thenReturn(List.of(trainingFeb, trainingOther));

        List<Training> result = streamService.getTrainingBySkillInFeb("S1");

        assertEquals(1, result.size());
        assertEquals("TR1", result.get(0).getId());
        assertNotEquals("TR2", result.get(0).getId());
    }

    @Test
    void getTrainingBySkillInFeb_noMatch() {
        when(trainingService.getAllTrainings())
                .thenReturn(List.of(trainingOther));

        assertTrue(streamService.getTrainingBySkillInFeb("S1").isEmpty());
    }

    // III. getScoreAndStatusByEmployee
    @Test
    void getScoreAndStatusByEmployee_success() {
        when(allocationService.getAllAllocations())
                .thenReturn(List.of(alloc1, alloc2));

        List<Allocation> result =
                streamService.getScoreAndStatusByEmployee("E1");

        assertEquals(1, result.size());
        assertEquals("A1", result.get(0).getId());
    }

    @Test
    void getScoreAndStatusByEmployee_ignoreNullEmployee() {
        Allocation badAlloc = new Allocation("A3", trainingFeb, null, "Completed", 50, "NA");

        when(allocationService.getAllAllocations())
                .thenReturn(List.of(badAlloc));

        assertTrue(streamService.getScoreAndStatusByEmployee("E1").isEmpty());
    }

    // IV. getEmployeesByTrainingSortedByScore
    @Test
    void getEmployeesByTrainingSortedByScore_success() {
        when(allocationService.getAllAllocations())
                .thenReturn(List.of(alloc2, alloc1)); // unsorted

        List<Employee> result =
                streamService.getEmployeesByTrainingSortedByScore("TR1");

        assertEquals(2, result.size());
        assertEquals("E1", result.get(0).getId()); // highest score first
    }

    @Test
    void getEmployeesByTrainingSortedByScore_noMatch() {
        when(allocationService.getAllAllocations())
                .thenReturn(List.of());

        assertTrue(streamService
                .getEmployeesByTrainingSortedByScore("X")
                .isEmpty());
    }

    // V. getTrainingsByTrainer
    @Test
    void getTrainingsByTrainer_success() {
        when(trainingService.getAllTrainings())
                .thenReturn(List.of(trainingFeb, trainingOther));

        List<Training> result =
                streamService.getTrainingsByTrainer("T1");

        assertEquals(2, result.size());
    }

    @Test
    void getTrainingsByTrainer_noMatch() {
        when(trainingService.getAllTrainings())
                .thenReturn(List.of(trainingFeb));

        assertTrue(streamService
                .getTrainingsByTrainer("X")
                .isEmpty());
    }

    // I. getEmployeesByTraining
    @Test
    void getEmployeesByTraining_success_distinct() {
        Allocation duplicate = new Allocation("A3", trainingFeb, emp1, "Completed", 85, "OK");

        when(allocationService.getAllAllocations())
                .thenReturn(List.of(alloc1, duplicate));

        List<Employee> result =
                streamService.getEmployeesByTraining("TR1");

        assertEquals(1, result.size()); // distinct employees
        assertEquals("E1", result.get(0).getId());
    }

    @Test
    void getEmployeesByTraining_empty() {
        when(allocationService.getAllAllocations())
                .thenReturn(List.of());

        assertTrue(streamService
                .getEmployeesByTraining("TR1")
                .isEmpty());
    }
}
