package com.htc.ems.model;

import java.io.Serializable;
import java.time.LocalDate;

public class Training implements Serializable {
    private static final long serialVersionUID = 1L;
    private String id;
    private String description;
    private LocalDate startdate;
    private LocalDate enddate;
    private Employee requestor;
    private Employee trainer;
    private Skill skill;
    
    public Training(String id, String description, LocalDate startdate, LocalDate enddate, Employee requestor,
            Employee trainer, Skill skill) {
        super();
        this.id = id;
        this.description = description;
        this.startdate = startdate;
        this.enddate = enddate;
        this.requestor = requestor;
        this.trainer = trainer;
        this.skill = skill;
    }
    
    public Training(String id, String description, LocalDate startdate, LocalDate enddate,String requestorId,
            String trainerId,String skillId) {
        super();
        this.id = id;
        this.description = description;
        this.startdate = startdate;
        this.enddate = enddate;
        
    }

    public Training() {
        super();
    }
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public LocalDate getStartdate() {
        return startdate;
    }
    public void setStartdate(LocalDate startdate) {
        this.startdate = startdate;
    }
    public LocalDate getEnddate() {
        return enddate;
    }
    public void setEnddate(LocalDate enddate) {
        this.enddate = enddate;
    }
    public Employee getRequestor() {
        return requestor;
    }
    public void setRequestor(Employee requestor) {
        this.requestor = requestor;
    }
    public Employee getTrainer() {
        return trainer;
    }
    public void setTrainer(Employee trainer) {
        this.trainer = trainer;
    }
    public Skill getSkill() {
        return skill;
    }
    public void setSkill(Skill skill) {
        this.skill = skill;
    }
    @Override
    public String toString() {
        return "Training [id=" + id + ", description=" + description + ", startdate=" + startdate + ", enddate="
                + enddate + ", requestor=" + requestor + ", trainer=" + trainer + ", skill=" + skill + "]";
    }
    
}