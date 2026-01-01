package com.mining.logbook.entity;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Equipment {

    @Id
    private int equipmentId;
    private String name;
    private String type;

    public int getEquipmentId() { return equipmentId; }
    public void setEquipmentId(int equipmentId) { this.equipmentId = equipmentId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
}
