package com.htc.ems.serviceImpl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.sql.SQLException;
import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.htc.ems.dao.Skilldao;
import com.htc.ems.exceptions.EmployeeNotFoundException;
import com.htc.ems.exceptions.SkillNotFoundException;
import com.htc.ems.model.Skill;

@ExtendWith(MockitoExtension.class)
class SkillServiceImplTest {

    @Mock
    private Skilldao dao;

    private SkillServiceImpl service;

    @BeforeEach
    void setUp() {
        service = new SkillServiceImpl(dao);
    }

    @Test
    void createSkill_success() throws SQLException {
        Skill s = new Skill("S1", "Java");
        when(dao.addSkill(s)).thenReturn(true);
        assertTrue(service.createSkill(s));
        verify(dao).addSkill(s);
    }

    @Test
    void createSkill_failure() throws SQLException {
        Skill s = new Skill("S2", "C++");
        when(dao.addSkill(s)).thenReturn(false);
        assertFalse(service.createSkill(s));
    }

    @ParameterizedTest
    @MethodSource("createSkillProvider")
    void createSkill_parametrized(Skill input, boolean daoReturn) throws SQLException {
        when(dao.addSkill(input)).thenReturn(daoReturn);
        assertEquals(daoReturn, service.createSkill(input));
    }

    static Stream<Arguments> createSkillProvider() {
        return Stream.of(
                Arguments.of(new Skill("S1", "Java"), true),
                Arguments.of(new Skill("S2", ""), false),
                Arguments.of(new Skill(null, "NoId"), false),
                Arguments.of((Skill) null, false)
        );
    }

    @Test
    @Timeout(1)
    void createSkill_timeout() throws SQLException {
        Skill s = new Skill("S-TIME", "TimeoutTest");
        when(dao.addSkill(s)).thenAnswer(inv -> {
            Thread.sleep(50); // simulate small delay
            return true;
        });
        assertTrue(service.createSkill(s));
    }

    @Test
    void updateSkill_success() throws SQLException, SkillNotFoundException {
        Skill s = new Skill("S3", "Go");
        when(dao.updateSkill(s)).thenReturn(true);
        assertTrue(service.updateSkill(s));
    }

    @Test
    void updateSkill_notFound() throws SQLException, SkillNotFoundException {
        Skill s = new Skill("S4", "Rust");
        when(dao.updateSkill(s)).thenThrow(new SkillNotFoundException("notfound"));
        assertFalse(service.updateSkill(s));
    }

    @Test
    void removeSkill_success() throws SQLException, SkillNotFoundException {
        when(dao.removeSkill("S1")).thenReturn(true);
        assertTrue(service.removeSkill("S1"));
    }

    @Test
    void removeSkill_notFound() throws SQLException, SkillNotFoundException {
        when(dao.removeSkill("X")).thenThrow(new SkillNotFoundException("x"));
        assertFalse(service.removeSkill("X"));
    }

    @Test
    void getAllSkills_success() throws SQLException {
        when(dao.fetchAllSkill()).thenReturn(List.of(new Skill("S1", "Java")));
        List<Skill> list = service.getAllSkills();
        assertNotNull(list);
        assertEquals(1, list.size());
    }

    @Test
    void getSkillById_success() throws SQLException, SkillNotFoundException {
        when(dao.fetchSkillById("S1")).thenReturn(new Skill("S1", "Java"));
        Skill s = service.getskillById("S1");
        assertNotNull(s);
        assertEquals("S1", s.getId());
    }

    @Test
    void getSkillById_notFound() throws SQLException, SkillNotFoundException {
        when(dao.fetchSkillById("X")).thenThrow(new SkillNotFoundException("x"));
        assertNull(service.getskillById("X"));
    }

    @Test
    void addSkillToEmployee_success() throws EmployeeNotFoundException {
        when(dao.addSkillToEmployee("E1", "S1")).thenReturn(true);
        assertTrue(service.addSkillToEmployee("E1", "S1"));
    }

    @Test
    void addSkillToEmployee_empNotFound() throws EmployeeNotFoundException {
        when(dao.addSkillToEmployee("E1", "S1")).thenThrow(new EmployeeNotFoundException("e"));
        assertFalse(service.addSkillToEmployee("E1", "S1"));
    }

    @Test
    void removeSkillsByEmployeeId_success() throws EmployeeNotFoundException {
        when(dao.removeSkillsByEmployeeId("E1")).thenReturn(true);
        assertTrue(service.removeSkillsByEmployeeId("E1"));
    }

    @Test
    void removeSkillsByEmployeeId_empNotFound() throws EmployeeNotFoundException {
        when(dao.removeSkillsByEmployeeId("E1")).thenThrow(new EmployeeNotFoundException("e"));
        assertFalse(service.removeSkillsByEmployeeId("E1"));
    }

    @Test
    void loadSkillsFromExcelToDB_success() {
        when(dao.loadSkillsFromExcelToDB()).thenReturn(true);
        assertTrue(service.loadSkillsFromExcelToDB());
    }

    @Test
    void loadSkillsFromExcelToDB_failure() {
        when(dao.loadSkillsFromExcelToDB()).thenReturn(false);
        assertFalse(service.loadSkillsFromExcelToDB());
    }
}