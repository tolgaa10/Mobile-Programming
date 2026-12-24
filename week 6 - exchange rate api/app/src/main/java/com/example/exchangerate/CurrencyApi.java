package com.example.exchangerate;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface CurrencyApi {
    @GET("rate/{from}/{to}")
    Call<RateResponse> getRate(@Path("from") String from,
                               @Path("to") String to);
}