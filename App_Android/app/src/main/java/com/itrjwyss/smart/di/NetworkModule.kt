package com.itrjwyss.smart.di

import android.util.Log
import com.itrjwyss.smart.BuildConfig
import com.itrjwyss.smart.SmartApp.Companion.APP_GENERAL_TAG
import com.itrjwyss.smart.data.remote.api.AuthApiService
import com.itrjwyss.smart.data.remote.api.ComponentApiService
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

fun provideConverterFactory(): GsonConverterFactory = GsonConverterFactory.create()

fun provideHttpClient() = OkHttpClient()
    .newBuilder()
    .readTimeout(60, TimeUnit.SECONDS)
    .connectTimeout(60, TimeUnit.SECONDS)
    .addInterceptor(
        HttpLoggingInterceptor { message ->
            Log.i(APP_GENERAL_TAG, message)
        }.apply {
            level = if (BuildConfig.DEBUG) HttpLoggingInterceptor.Level.BODY else HttpLoggingInterceptor.Level.NONE
        }
    )
    .build()

fun provideRetrofit(
    okHttpClient: OkHttpClient,
    gsonConverterFactory: GsonConverterFactory
): Retrofit = Retrofit.Builder()
    .baseUrl("https://giocondalabs.com/")
    .client(okHttpClient)
    .addConverterFactory(gsonConverterFactory)
    .build()

fun provideAuthService(retrofit: Retrofit): AuthApiService =
    retrofit.create(AuthApiService::class.java)

fun provideComponentService(retrofit: Retrofit): ComponentApiService =
    retrofit.create(ComponentApiService::class.java)

val networkModule = module {
    single { provideConverterFactory() }
    single { provideHttpClient() }
    single { provideRetrofit(get(), get()) }
    single { provideAuthService(get()) }
    single { provideComponentService(get()) }
}
