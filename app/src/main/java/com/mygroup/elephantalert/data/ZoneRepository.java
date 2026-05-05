package com.mygroup.elephantalert.data;

import android.content.Context;
import androidx.lifecycle.LiveData;
import com.mygroup.elephantalert.model.DangerZoneEntity;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ZoneRepository {
    private final ZoneDao zoneDao;
    private final ElephantApi api;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    public ZoneRepository(Context context) {
        AppDatabase db = AppDatabase.getInstance(context);
        zoneDao = db.zoneDao();
        api = ApiClient.getInstance();
    }

    public LiveData<List<DangerZoneEntity>> getZones() {
        return zoneDao.getActiveZones();
    }

    public void syncZonesFromBackend() {
        executor.execute(() -> {
            try {
                retrofit2.Response<List<DangerZoneEntity>> response = api.getDangerZones().execute();
                if (response.isSuccessful() && response.body() != null) {
                    zoneDao.clearAll();
                    zoneDao.insertAll(response.body());
                }
            } catch (Exception e) {
                e.printStackTrace(); // API offline → keeps using cached Room data
            }
        });
    }
}