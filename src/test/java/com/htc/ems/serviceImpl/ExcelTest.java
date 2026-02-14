package com.htc.ems.serviceImpl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.io.File;
import java.nio.file.Files;
import java.time.LocalDate;
import java.time.Month;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.htc.ems.dao.Allocationdao;
import com.htc.ems.model.Allocation;
import com.htc.ems.model.Employee;
import com.htc.ems.model.Training;
import com.htc.ems.model.Skill;

@ExtendWith(MockitoExtension.class)
class ExcelTest {

    @Mock
    Allocationdao allocationdao;

    @Test
    void writeSkills_createsFile() throws Exception {
        File out = new File("Skills.xlsx");
        if (out.exists()) out.delete();
        List<Skill> skills = List.of(new Skill("S1", "Java"), new Skill(null, null));
        Excel.writeCompletedTrainings(skills);
        assertTrue(out.exists());
        // cleanup
        Files.deleteIfExists(out.toPath());
    }

    @Test
    void writeCompletedTrainings_withAllocationdao_writesFile() throws Exception {
        File out = new File("CompletedTrainings.xlsx");
        if (out.exists()) out.delete();

        Employee emp = new Employee("E1", "John", null, "Dev", "IT");
        Employee trainer = new Employee("TR1", "T", null, "", "");
        Skill skill = new Skill("S1", "Java");
        Training t = new Training();
        t.setId("TR1");
        t.setDescription("Desc");
        t.setStartdate(LocalDate.of(2023, Month.FEBRUARY, 10));
        t.setEnddate(LocalDate.of(2023, Month.FEBRUARY, 20));
        t.setRequestor(emp);
        t.setTrainer(trainer);
        t.setSkill(skill);

        Allocation a = new Allocation("A1", t, emp, "Completed", 95, "Good");

        when(allocationdao.getAllAllocations()).thenReturn(List.of(a));

        Excel.writeCompletedTrainings(Month.FEBRUARY, 2023, allocationdao);

        assertTrue(out.exists());
        Files.deleteIfExists(out.toPath());
    }
}