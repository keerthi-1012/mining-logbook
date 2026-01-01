package com.mining.logbook.entity;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class ShiftLog {

    @Id
    private int shiftId;
    private String shiftName;

    public int getShiftId() { return shiftId; }
    public void setShiftId(int shiftId) { this.shiftId = shiftId; }

    public String getShiftName() { return shiftName; }
    public void setShiftName(String shiftName) { this.shiftName = shiftName; }
}
