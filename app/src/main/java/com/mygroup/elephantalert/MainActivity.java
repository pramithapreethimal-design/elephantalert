package com.mygroup.elephantalert;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.ViewModelProvider;
import com.mygroup.elephantalert.databinding.ActivityMainBinding;
import com.mygroup.elephantalert.model.DangerZone;
import com.mygroup.elephantalert.ui.ReportActivity;
import com.mygroup.elephantalert.ui.SafetyTipsActivity;
import com.mygroup.elephantalert.utils.ZoneMonitor;
import com.mygroup.elephantalert.viewmodel.MainViewModel;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    private MainViewModel mainViewModel;
    private ZoneMonitor zoneMonitor;

    private final ActivityResultLauncher<String[]> requestPermissions =
            registerForActivityResult(new ActivityResultContracts.RequestMultiplePermissions(), result -> {
                boolean fineLoc = result.getOrDefault(Manifest.permission.ACCESS_FINE_LOCATION, false);
                boolean notif = result.getOrDefault(Manifest.permission.POST_NOTIFICATIONS, true);
                if (fineLoc && notif) startZoneMonitoring();
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        mainViewModel = new ViewModelProvider(this).get(MainViewModel.class);
        setupObservers();
        setupClickListeners();
        requestRequiredPermissions();

        // 🔸 Try backend sync. If offline, Room keeps working.
        mainViewModel.syncZones();
    }

    private void setupObservers() {
        mainViewModel.getZones().observe(this, zoneEntities -> {
            if (zoneEntities != null && !zoneEntities.isEmpty()) {
                List<DangerZone> runtimeZones = new ArrayList<>();


                for (com.mygroup.elephantalert.model.DangerZoneEntity e : zoneEntities) {
                    runtimeZones.add(e.toDangerZone());
                }

                startZoneMonitoring(runtimeZones);
            }
        });
    }

    private void requestRequiredPermissions() {
        List<String> perms = new ArrayList<>();
        perms.add(Manifest.permission.ACCESS_FINE_LOCATION);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) perms.add(Manifest.permission.POST_NOTIFICATIONS);

        boolean allGranted = perms.stream().allMatch(p -> ContextCompat.checkSelfPermission(this, p) == PackageManager.PERMISSION_GRANTED);
        if (allGranted) mainViewModel.syncZones();
        else requestPermissions.launch(perms.toArray(new String[0]));
    }

    private void startZoneMonitoring() {
        // Fallback mock data if Room is empty
        List<DangerZone> mock = new ArrayList<>();
        mock.add(new DangerZone(6.9271, 79.8612, 500, "Test Zone (Mock)"));
        startZoneMonitoring(mock);
    }

    private void startZoneMonitoring(List<DangerZone> zones) {
        if (zoneMonitor != null) zoneMonitor.stop();
        zoneMonitor = new ZoneMonitor(this, zones);
        zoneMonitor.start();
    }

    private void setupClickListeners() {
        binding.btnTips.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, SafetyTipsActivity.class)));
        binding.btnReport.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, ReportActivity.class)));
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (zoneMonitor != null) zoneMonitor.stop();
    }
}