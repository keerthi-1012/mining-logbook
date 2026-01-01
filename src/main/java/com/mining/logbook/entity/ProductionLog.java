package com.mining.logbook.entity;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class ProductionLog {

    @Id
    private int logId;
    private int mineId;
    private int tonnes;

    public int getLogId() { return logId; }
    public void setLogId(int logId) { this.logId = logId; }

    public int getMineId() { return mineId; }
    public void setMineId(int mineId) { this.mineId = mineId; }

    public int getTonnes() { return tonnes; }
    public void setTonnes(int tonnes) { this.tonnes = tonnes; }
}
