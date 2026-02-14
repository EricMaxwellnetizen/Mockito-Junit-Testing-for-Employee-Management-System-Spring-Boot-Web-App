package com.htc.ems.model;

import java.io.Serializable;

public class Allocation implements Serializable {
    private static final long serialVersionUID = 1L;
    private String id;
    private Training training;
    private Employee employee;
    private String status;
    private int score;
    private String remark;
    public Allocation(String id, Training training, Employee employee, String status, int score, String remark) {
        super();
        this.id = id;
        this.training = training;
        this.employee = employee;
        this.status = status;
        this.score = score;
        this.remark = remark;
    }
    public Allocation() {
        super();
    }
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public Training getTraining() {
        return training;
    }
    public void setTraining(Training training) {
        this.training = training;
    }
    public Employee getEmployee() {
        return employee;
    }
    public void setEmployee(Employee employee) {
        this.employee = employee;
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
        return "Allocation [id=" + id + ", training=" + training + ", employee=" + employee + ", status=" + status
                + ", score=" + score + ", remark=" + remark + "]";
    }
    
    

}