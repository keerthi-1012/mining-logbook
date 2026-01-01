package com.mining.logbook.entity;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class EquipmentUsage {

    @Id
    private int usageId;
    private int hours;

    public int getUsageId() { return usageId; }
    public void setUsageId(int usageId) { this.usageId = usageId; }

    public int getHours() { return hours; }
    public void setHours(int hours) { this.hours = hours; }
}
