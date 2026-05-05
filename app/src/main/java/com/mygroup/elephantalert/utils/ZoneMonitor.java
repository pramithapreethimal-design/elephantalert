package com.mygroup.elephantalert.utils;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Looper;

import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.Priority;
import com.mygroup.elephantalert.model.DangerZone;

import java.util.List;

public class ZoneMonitor {

    private final Context context;
    private final List<DangerZone> zones;
    private final FusedLocationProviderClient locationClient;
    private final LocationRequest locationRequest;
    private final LocationCallback locationCallback;

    private String currentZoneName = "";
    private boolean hasAlertedForCurrentZone = false;

    public ZoneMonitor(Context context, List<DangerZone> zones) {
        this.context = context;
        this.zones = zones;
        this.locationClient = LocationServices.getFusedLocationProviderClient(context);

        // ✅ FIXED: Added "new"
        locationRequest = new LocationRequest.Builder(
                Priority.PRIORITY_HIGH_ACCURACY, 10000
        ).setMinUpdateIntervalMillis(5000)
                .build();

        locationCallback = new LocationCallback() {
            @Override
            public void onLocationResult(@NonNull LocationResult result) {
                if (result == null) return;

                Location current = result.getLastLocation();
                if (current != null) {
                    checkZones(current);
                }
            }
        };
    }

    private void checkZones(Location current) {
        for (DangerZone zone : zones) {

            float[] results = new float[1];

            Location.distanceBetween(
                    current.getLatitude(),
                    current.getLongitude(),
                    zone.lat,
                    zone.lng,
                    results
            );

            float distance = results[0];

            if (distance <= zone.radiusMeters) {

                if (!zone.name.equals(currentZoneName)) {
                    currentZoneName = zone.name;
                    hasAlertedForCurrentZone = false;
                }

                if (!hasAlertedForCurrentZone) {
                    AlertManager.showZoneAlert(context, zone.name);
                    hasAlertedForCurrentZone = true;
                }

                return;
            }
        }

        currentZoneName = "";
        hasAlertedForCurrentZone = false;
    }

    public void start() {
        if (ActivityCompat.checkSelfPermission(context,
                Manifest.permission.ACCESS_FINE_LOCATION)
                == PackageManager.PERMISSION_GRANTED) {

            locationClient.requestLocationUpdates(
                    locationRequest,
                    locationCallback,
                    Looper.getMainLooper()
            );
        }
    }

    public void stop() {
        locationClient.removeLocationUpdates(locationCallback);
    }
}