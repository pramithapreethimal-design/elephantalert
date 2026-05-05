package com.mygroup.elephantalert.model;

public class DangerZone {
    public double lat, lng, radiusMeters;
    public String name;

    public DangerZone(double lat, double lng, double radiusMeters, String name) {
        this.lat = lat;
        this.lng = lng;
        this.radiusMeters = radiusMeters;
        this.name = name;
    }
}