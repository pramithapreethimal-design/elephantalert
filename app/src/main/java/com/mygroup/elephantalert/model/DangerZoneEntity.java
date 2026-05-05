package com.mygroup.elephantalert.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "danger_zones")
public class DangerZoneEntity {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public String name;
    public double latitude;
    public double longitude;
    public double radiusMeters;
    public boolean isActive;

    public DangerZoneEntity(String name, double latitude, double longitude, double radiusMeters, boolean isActive) {
        this.name = name;
        this.latitude = latitude;
        this.longitude = longitude;
        this.radiusMeters = radiusMeters;
        this.isActive = isActive;
    }

    // Convert to runtime model for ZoneMonitor
    public com.mygroup.elephantalert.model.DangerZone toDangerZone() {
        return new com.mygroup.elephantalert.model.DangerZone(latitude, longitude, radiusMeters, name);
    }
}