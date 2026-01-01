package com.mining.logbook.entity;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class SafetyIncident {

    @Id
    private int incidentId;
    private String description;

    public int getIncidentId() { return incidentId; }
    public void setIncidentId(int incidentId) { this.incidentId = incidentId; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
