package com.mining.logbook.entity;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Worker {

    @Id
    private int workerId;
    private String name;
    private String role;

    public int getWorkerId() { return workerId; }
    public void setWorkerId(int workerId) { this.workerId = workerId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}
