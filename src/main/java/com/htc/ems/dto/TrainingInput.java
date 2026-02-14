package com.htc.ems.dto;

import java.time.LocalDate;

public class TrainingInput {

	private String id;
	private String Description;
	private LocalDate startDate;
	private LocalDate EndDate;
	private String requestorId;
	private String trainerId;
	private String skillId;
	

	public TrainingInput() {
		super();
	}


	public TrainingInput(String id, String description, LocalDate startDate, LocalDate endDate, String requestorId,
			String trainerId, String skillId) {
		super();
		this.id = id;
		this.Description = description;
		this.startDate = startDate;
		this.EndDate = endDate;
		this.requestorId = requestorId;
		this.trainerId = trainerId;
		this.skillId = skillId;
	}


	@Override
	public String toString() {
		return "TrainingInput [id=" + id + ", Description=" + Description + ", startDate=" + startDate + ", EndDate="
				+ EndDate + ", requestorId=" + requestorId + ", trainerId=" + trainerId + ", skillId=" + skillId + "]";
	}


	public String getId() {
		return id;
	}


	public void setId(String id) {
		this.id = id;
	}


	public String getDescription() {
		return Description;
	}


	public void setDescription(String description) {
		Description = description;
	}


	public LocalDate getStartDate() {
		return startDate;
	}


	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}


	public LocalDate getEndDate() {
		return EndDate;
	}


	public void setEndDate(LocalDate endDate) {
		EndDate = endDate;
	}


	public String getRequestorId() {
		return requestorId;
	}


	public void setRequestorId(String requestorId) {
		this.requestorId = requestorId;
	}


	public String getTrainerId() {
		return trainerId;
	}


	public void setTrainerId(String trainerId) {
		this.trainerId = trainerId;
	}


	public String getSkillId() {
		return skillId;
	}


	public void setSkillId(String skillId) {
		this.skillId = skillId;
	}




	
	
	
	
}
