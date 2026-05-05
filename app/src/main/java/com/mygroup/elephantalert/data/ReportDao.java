package com.mygroup.elephantalert.data;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.mygroup.elephantalert.model.ReportEntity;
import java.util.List;

@Dao
public interface ReportDao {
    @Insert
    long insert(ReportEntity report);

    @Query("SELECT * FROM user_reports WHERE status = 'pending'")
    List<ReportEntity> getPendingReports();

    @Update
    void updateStatus(ReportEntity report);
}