package com.example.lks_jabar_sajidan_smk_ypc

import android.content.Context
import com.google.gson.Gson
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    private val BASE_URL = "https://lks.makeredu.id/"
    fun getInstance(context: Context, token: String): ApiService{
        val client = OkHttpClient.Builder()
            .addInterceptor {
                chain->
                val origin = chain.request()
                val token = SessionManager.getToken(context)
                val newBuilder = origin.newBuilder()
                if (!token.isNullOrEmpty()){
                    newBuilder.addHeader("Authorization", "Bearer $token")
                }
                val request = newBuilder.build()
                chain.proceed(request)
            }
            .build()
        val retrofit = Retrofit.Builder()
            .client(client)
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        return retrofit.create(ApiService::class.java)
    }
}