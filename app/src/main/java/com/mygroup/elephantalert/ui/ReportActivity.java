package com.mygroup.elephantalert.ui;
import com.mygroup.elephantalert.worker.ReportSyncWorker; // ✅ ADD THIS
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.work.Constraints;
import androidx.work.NetworkType;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import com.mygroup.elephantalert.data.AppDatabase;
import com.mygroup.elephantalert.databinding.ActivityReportBinding;
import com.mygroup.elephantalert.model.ReportEntity;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ReportActivity extends AppCompatActivity {
    private ActivityReportBinding binding;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityReportBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Mock location (swap with real GPS later)
        double mockLat = 6.9271;
        double mockLng = 79.8612;
        binding.tvLocation.setText("Lat: " + mockLat + ", Lng: " + mockLng);

        binding.btnSubmit.setOnClickListener(v -> {
            String notes = binding.etNotes.getText().toString().trim();
            submitReport(mockLat, mockLng, notes);
        });
    }

    private void submitReport(double lat, double lng, String notes) {
        binding.btnSubmit.setEnabled(false);
        binding.btnSubmit.setText("Submitting...");

        executor.execute(() -> {
            // 1. Save locally (Room)
            ReportEntity report = new ReportEntity(lat, lng, notes);
            AppDatabase.getInstance(this).reportDao().insert(report);

            // 2. Enqueue background sync (runs when internet is available)
            Constraints constraints = new Constraints.Builder()
                    .setRequiredNetworkType(NetworkType.CONNECTED)
                    .build();

            OneTimeWorkRequest syncWork = new OneTimeWorkRequest.Builder(ReportSyncWorker.class)
                    .setConstraints(constraints)
                    .build();

            WorkManager.getInstance(this).enqueue(syncWork);

            // 3. UI feedback on main thread
            runOnUiThread(() -> {
                Toast.makeText(this, "Report saved! Will sync when online.", Toast.LENGTH_LONG).show();
                binding.btnSubmit.setEnabled(true);
                binding.btnSubmit.setText("SUBMIT REPORT");
                finish();
            });
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdownNow(); // Prevent memory leaks
    }
}