package com.mygroup.elephantalert.data;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.mygroup.elephantalert.model.DangerZoneEntity;
import com.mygroup.elephantalert.model.ReportEntity;

@Database(
        entities = {DangerZoneEntity.class, ReportEntity.class},
        version = 2,
        exportSchema = false
)
public abstract class AppDatabase extends RoomDatabase {
    // DAOs
    public abstract ZoneDao zoneDao();
    public abstract ReportDao reportDao();

    // 🔑 SINGLETON PATTERN (Fixes your error)
    private static volatile AppDatabase INSTANCE;

    public static AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    AppDatabase.class, "elephant_alert_db")
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}