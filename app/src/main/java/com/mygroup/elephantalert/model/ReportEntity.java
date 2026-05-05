package com.mygroup.elephantalert.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "user_reports")
public class ReportEntity {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public double latitude;
    public double longitude;
    public String notes;
    public String status; // "pending", "synced", "failed"
    public long timestamp;

    public ReportEntity(double latitude, double longitude, String notes) {
        this.latitude = latitude;
        this.longitude = longitude;
        this.notes = notes;
        this.status = "pending";
        this.timestamp = System.currentTimeMillis();
    }
}