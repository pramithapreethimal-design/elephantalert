package com.mygroup.elephantalert.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.mygroup.elephantalert.data.ZoneRepository;
import com.mygroup.elephantalert.model.DangerZoneEntity;
import java.util.List;

public class MainViewModel extends AndroidViewModel {
    private final ZoneRepository repository;
    private final LiveData<List<DangerZoneEntity>> zones;

    public MainViewModel(Application application) {
        super(application);
        repository = new ZoneRepository(application);
        zones = repository.getZones();
    }

    public LiveData<List<DangerZoneEntity>> getZones() { return zones; }
    public void syncZones() { repository.syncZonesFromBackend(); }
}