package com.example.lks_jabar_sajidan_smk_ypc

import retrofit2.Call
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.POST

interface ApiService {
    @Headers("x-api-key: 8a3282f41b4c881ab951b2a8998c4645")
    @POST("auth/login")
    @FormUrlEncoded
    fun login(
        @Field("username") username: String,
        @Field("password") password: String,
    ): Call<LoginResponse>

    @Headers("x-api-key: 8a3282f41b4c881ab951b2a8998c4645")
    @GET("products")
    fun getProducts(): Call<MenuModel>

    @Headers("x-api-key: 8a3282f41b4c881ab951b2a8998c4645")
    @GET("auth/profile")
    fun getProfile(): Call<AkunResponse>

    @FormUrlEncoded
    @Headers("x-api-key: 8a3282f41b4c881ab951b2a8998c4645")
    @POST("auth/register")
    fun daftarRequest(
        @Field("username") username: String,
        @Field("fullname") fullname: String,
        @Field("address") address: String,
        @Field("password") password: String,
    ): Call<DaftarResponse>
}