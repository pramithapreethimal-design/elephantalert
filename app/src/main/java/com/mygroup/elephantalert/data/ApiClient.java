package com.mygroup.elephantalert.data;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ApiClient {

    private static final String BASE_URL = "http://10.0.2.2:8080/";
    private static Retrofit retrofit;
    private static ElephantApi apiInterface;

    public static ElephantApi getInstance() {

        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }

        if (apiInterface == null) {
            apiInterface = retrofit.create(ElephantApi.class);
        }

        return apiInterface;
    }
}