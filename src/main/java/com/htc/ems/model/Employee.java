package com.htc.ems.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

public class Employee  implements Serializable{
	private static final long serialVersionUID = 1L;
private String id;
private String name ;
private LocalDate doj;
private String designation;
private String department;
private List<Skill> skills;

public Employee(String id, String name, LocalDate doj, String designation, String department, List<Skill> skills) {
	super();
	this.id = id;
	this.name = name;
	this.doj = doj;
	this.designation = designation;
	this.department = department;
	this.skills = skills;
}


public Employee(String id, String name, LocalDate doj, String designation, String department) {
	super();
	this.id = id;
	this.name = name;
	this.doj = doj;
	this.designation = designation;
	this.department = department;
}


public Employee() {
	super();
}


public String getId() {
	return id;
}
public void setId(String id) {
	this.id = id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public LocalDate getDoj() {
	return doj;
}
public void setDoj(LocalDate doj) {
	this.doj = doj;
}
public String getDesignation() {
	return designation;
}
public void setDesignation(String designation) {
	this.designation = designation;
}
public String getDepartment() {
	return department;
}
public void setDepartment(String department) {
	this.department = department;
}
public List<Skill>  getSkills() {
	return skills;
}
public void setSkills(List<Skill> skills) {
	this.skills = skills;
}
@Override
public String toString() {
	return "Employee [id=" + id + ", name=" + name + ", doj=" + doj + ", designation=" + designation + ", department="
			+ department + ", skills=" + skills + "]";
}

}
