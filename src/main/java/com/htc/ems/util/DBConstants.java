package com.htc.ems.util;

public class DBConstants {
	// Employee
public static final String CREATEEMPQUERY = "INSERT INTO employee_emp (emp_id, emp_name, emp_doj, emp_designation, emp_department) VALUES (?, ?, ?, ?, ?)";
public static final String UPDATEEMPQUERY = "UPDATE employee_emp SET emp_name = ?, emp_doj = ?, emp_designation = ?, emp_department = ? WHERE emp_id = ?";
public static final String DELETEQUERY = "DELETE FROM employee_emp WHERE emp_id = ?";
public static final String GETALLEMPSQUERY = "SELECT * FROM employee_emp";
public static final String GET_EMP_ID ="SELECT * FROM employee_emp WHERE emp_id = ?";

// Skill
public static final String CREATESKILLPQUERY = "INSERT INTO skills_emp (skill_id, description) VALUES (?, ?)";
public static final String UPDATESKILLQUERY = "UPDATE skills_emp SET description = ? WHERE skill_id = ?";
public static final String DELETESKILLQUERY = "DELETE FROM skills_emp WHERE skill_id = ?";
public static final String GETALLSKILLSQUERY = "SELECT * FROM skills_emp";
public static final String GET_SKILL_BYID="SELECT skill_id, description FROM skills_emp where skill_id =? ";

// Training
public static final String CREATETRAININGQUERY = "INSERT INTO training_emp(training_id,description,start_date,end_date,requestor_id,trainer,skill) VALUES (?,?,?,?,?,?,?)";
public static final String UPDATETRAININGQUERY = "UPDATE training_emp SET description = ?, start_date = ?, end_date = ?, requestor_id = ?, trainer = ?, skill = ? WHERE training_id = ?";
public static final String DELETETRAININGQUERY = "DELETE FROM training_emp WHERE training_id = ?";
public static final String GETALLTRAININGSQUERY = "SELECT * FROM training_emp";
public static final String GET_TRAINING_BY_ID ="SELECT * FROM training_emp WHERE training_id=?";
// Allocation
public static final String CREATEALLOCATIONQUERY = "INSERT INTO allocation_emp(allocation_id,training,employee,status,score,remark) VALUES (?,?,?,?,?,?)";
public static final String UPDATEALLOCATIONQUERY = "UPDATE allocation_emp SET training=?,employee=?,status=?,score=?,remark=? WHERE allocation_id=? ";
public static final String DELETEALLOCATIONQUERY = "DELETE FROM allocation_emp WHERE  allocation_id=?";
public static final String GETALLALLOCATIONSQUERY = "SELECT * FROM allocation_emp";
public static final String GET_AllOCATION_BY_ID ="SELECT * FROM allocation_emp WHERE allocation_id=?";
public static final String GET_ALLOCATIONS_WITH_EMPLOYEE = "SELECT a.training_id, a.score, e.id, e.name, e.doj, e.designation, e.department FROM allocation_emp a JOIN employee_emp e ON a.employee_id = e.id";

//EMPLOYEE_SKILL
public static final String INSERT_EMP_SKILL ="INSERT INTO EMP_SKILL(skill_id, emp_id) VALUES (?,?)";
public static final String  GET_ALl_EMP_SKILL ="SELECT * FROM EMP_SKILL";
public static final String GET_EMP_SKILL_BY_ID ="SELECT * FROM EMP_SKILL WHERE emp_id=?";
public static final String UPDATE_EMP_SKILL ="UPDATE EMP_SKILL SET skill_id WHERE emp_id=? ";
public static final String DELETE_EMP_SKILL ="DELETE FROM EMP_SKILL WHERE  skill_id=?";

public static final String Get_Skills_from_SkillTable_by_empId = 
" select * from skills_emp where skill_id in (select skill_id from EMP_SKILL WHERE emp_id = ?)";




private DBConstants() {
	throw new AssertionError("This is a Constants class and shouldn't be instantiated !! ");
    } 

}