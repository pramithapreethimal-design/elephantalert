package com.mygroup.elephantalert.worker;
import com.mygroup.elephantalert.data.ApiClient;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.mygroup.elephantalert.data.AppDatabase;
import com.mygroup.elephantalert.data.ElephantApi;
import com.mygroup.elephantalert.data.ReportDao;
import com.mygroup.elephantalert.model.ReportEntity;

import java.util.List;
import retrofit2.Call;
import retrofit2.Response;
import okhttp3.ResponseBody;

public class ReportSyncWorker extends Worker {
    private final ReportDao reportDao;
    private final ElephantApi api;

    public ReportSyncWorker(@NonNull Context context, @NonNull WorkerParameters params) {
        super(context, params);
        reportDao = AppDatabase.getInstance(context).reportDao();
        api = ApiClient.getInstance();
    }

    @NonNull
    @Override
    public Result doWork() {
        try {
            List<ReportEntity> pending = reportDao.getPendingReports();
            if (pending.isEmpty()) return Result.success();

            for (ReportEntity report : pending) {
                Call<ResponseBody> call = api.submitReport(report);
                Response<ResponseBody> response = call.execute();

                if (response.isSuccessful()) {
                    report.status = "synced";
                    reportDao.updateStatus(report);
                } else {
                    report.status = "failed";
                    reportDao.updateStatus(report);
                }
            }
            return Result.success();
        } catch (Exception e) {
            e.printStackTrace();
            return Result.retry();
        }
    }
}