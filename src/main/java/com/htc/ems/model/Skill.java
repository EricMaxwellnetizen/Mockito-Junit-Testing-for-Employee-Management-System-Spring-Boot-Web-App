package com.htc.ems.model;

import java.io.Serializable;

public class Skill implements Serializable {
    private static final long serialVersionUID = 1L;
    private String id;
    private String description;
    public Skill(String id, String description) {
        super();
        this.id = id;
        this.description = description;
    }
    public Skill() {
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
    @Override
    public String toString() {
        return "Skill [id=" + id + ", description=" + description + "]";
    }

}