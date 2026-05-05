package com.mygroup.elephantalert.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import com.mygroup.elephantalert.model.DangerZoneEntity;
import java.util.List;

@Dao
public interface ZoneDao {
    @Query("SELECT * FROM danger_zones WHERE isActive = 1")
    LiveData<List<DangerZoneEntity>> getActiveZones();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<DangerZoneEntity> zones);

    @Query("DELETE FROM danger_zones")
    void clearAll();
}