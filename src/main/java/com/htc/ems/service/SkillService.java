package com.htc.ems.service;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import com.htc.ems.model.Skill;



public interface SkillService {
	boolean createSkill(Skill skill) throws SQLException;
	boolean updateSkill(Skill skill) throws SQLException;
	boolean removeSkill(String id) throws SQLException;
	List<Skill> getAllSkills() throws SQLException;
//	List<Skill> readFromExcel(String inputFile) throws FileNotFoundException, IOException;
//	boolean loadExcelToDb(List<Skill> skillList) throws FileNotFoundException,IOException, SQLException;
	Skill getskillById(String skillId) throws SQLException;
	boolean addSkillToEmployee(String empId, String skillId);
	boolean removeSkillsByEmployeeId(String empId);
	boolean loadSkillsFromExcelToDB();
	
}
