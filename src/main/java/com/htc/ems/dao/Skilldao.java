package com.htc.ems.dao;

import java.util.List;
import java.util.Optional;

import com.htc.ems.exceptions.EmployeeNotFoundException;
import com.htc.ems.exceptions.SkillNotFoundException;
import com.htc.ems.model.Skill;

public interface Skilldao {
	List<Skill> fetchAllSkill();
	Skill fetchSkillById(String id) throws SkillNotFoundException;
	boolean addSkill(Skill skill);
	boolean removeSkill(String id) throws SkillNotFoundException;
	boolean updateSkill(Skill skill) throws SkillNotFoundException;
	public boolean addSkillToEmployee(String empId, String skillId) throws EmployeeNotFoundException;
	public boolean removeSkillsByEmployeeId(String empId) throws EmployeeNotFoundException ;
//	public List<Skill> fetchSkillsByEmployeeId(String empId) throws EmployeeNotFoundException ;
	public boolean loadSkillsFromExcelToDB() ;


}
