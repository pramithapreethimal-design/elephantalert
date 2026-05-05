package com.mygroup.elephantalert.data;

import com.mygroup.elephantalert.model.DangerZoneEntity;
import com.mygroup.elephantalert.model.ReportEntity;
import java.util.List;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface ElephantApi {

    @GET("api/danger-zones")
    Call<List<DangerZoneEntity>> getDangerZones();

    @POST("api/reports")
    Call<ResponseBody> submitReport(@Body ReportEntity report);
}