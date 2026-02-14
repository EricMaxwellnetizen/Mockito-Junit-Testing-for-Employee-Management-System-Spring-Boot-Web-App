package com.htc.ems.dto;

public class AllocationInput {
	
	private String id;
	private String trainingId;
	private String employeeId;
	private String status;
	private int score;
	private String remark;
	
	public AllocationInput(String id, String trainingId, String employeeId, String status, int score, String remark) {
		super();
		this.id = id;
		this.trainingId = trainingId;
		this.employeeId = employeeId;
		this.status = status;
		this.score = score;
		this.remark = remark;
	}
	public AllocationInput() {
		super();
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getTrainingId() {
		return trainingId;
	}
	public void setTrainingId(String trainingId) {
		this.trainingId = trainingId;
	}
	public String getEmployeeId() {
		return employeeId;
	}
	public void setEmployeeId(String employeeId) {
		this.employeeId = employeeId;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public int getScore() {
		return score;
	}
	public void setScore(int score) {
		this.score = score;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	@Override
	public String toString() {
		return "AllocationInput [id=" + id + ", trainingId=" + trainingId + ", employeeId=" + employeeId + ", status="
				+ status + ", score=" + score + ", remark=" + remark + "]";
	}

}
