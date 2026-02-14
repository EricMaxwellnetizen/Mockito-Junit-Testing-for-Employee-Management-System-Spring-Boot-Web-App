package com.htc.ems.serviceImpl;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.nio.file.Files;
import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import com.htc.ems.model.Employee;
import com.htc.ems.model.Skill;
import com.htc.ems.model.Training;
import com.htc.ems.model.Allocation;

class SerialiseTest {

    @Test
    void serializeDeserializeEmployee_cycle() throws Exception {
        Employee e = new Employee("E1", "John", LocalDate.now(), "Dev", "IT");
        File tmp = File.createTempFile("employee_test", ".ser");
        tmp.deleteOnExit();
        Serialise.serializeEmployee(e, tmp.getAbsolutePath());
        Employee read = Serialise.deserializeEmployee(tmp.getAbsolutePath());
        assertNotNull(read);
        assertEquals(e.getId(), read.getId());
    }

    @Test
    void serializeDeserializeSkill_cycle() throws Exception {
        Skill s = new Skill("S1", "Java");
        File tmp = File.createTempFile("skill_test", ".ser");
        tmp.deleteOnExit();
        Serialise.serializeSkill(s, tmp.getAbsolutePath());
        Skill read = Serialise.deserializeSkill(tmp.getAbsolutePath());
        assertNotNull(read);
        assertEquals(s.getId(), read.getId());
    }

    @Test
    void serializeDeserializeTraining_cycle() throws Exception {
        // use no-arg constructor and setters to avoid ambiguous constructor overload resolution with nulls
        Training t = new Training();
        t.setId("T1");
        t.setDescription("Desc");
        t.setStartdate(LocalDate.now());
        t.setEnddate(LocalDate.now().plusDays(1));
        File tmp = File.createTempFile("training_test", ".ser");
        tmp.deleteOnExit();
        Serialise.serializeTraining(t, tmp.getAbsolutePath());
        Training read = Serialise.deserializeTraining(tmp.getAbsolutePath());
        assertNotNull(read);
        assertEquals(t.getId(), read.getId());
    }

    @Test
    void serializeDeserializeAllocation_cycle() throws Exception {
        Allocation a = new Allocation();
        a.setId("A1");
        File tmp = File.createTempFile("alloc_test", ".ser");
        tmp.deleteOnExit();
        Serialise.serializeAllocation(a, tmp.getAbsolutePath());
        Allocation read = Serialise.deserializeAllocation(tmp.getAbsolutePath());
        assertNotNull(read);
        assertEquals(a.getId(), read.getId());
    }

    @Test
    void deserializeNonExistent_throws() {
        assertThrows(Exception.class, () -> Serialise.deserializeEmployee("non-existent-file.ser"));
    }

    @Test
    @Timeout(1)
    void multipleSerializations_quick() throws Exception {
        for (int i = 0; i < 50; i++) {
            File tmp = File.createTempFile("sampl", ".ser");
            Serialise.serializeSkill(new Skill("S" + i, "D" + i), tmp.getAbsolutePath());
            Files.deleteIfExists(tmp.toPath());
        }
    }

}