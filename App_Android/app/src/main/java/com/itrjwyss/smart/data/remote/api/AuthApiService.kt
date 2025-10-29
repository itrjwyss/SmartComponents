package com.itrjwyss.smart.data.remote.api

import com.itrjwyss.smart.data.remote.model.request.LoginRequest
import com.itrjwyss.smart.data.remote.model.request.RegisterRequest
import com.itrjwyss.smart.data.remote.model.response.BaseResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApiService {

    companion object {
        private const val AUTH_ENDPOINT = "/api/auth"
    }

    @POST("$AUTH_ENDPOINT/register")
    suspend fun register(@Body request: RegisterRequest): Response<BaseResponse>

    @POST("$AUTH_ENDPOINT/login")
    suspend fun login(@Body request: LoginRequest): Response<BaseResponse>
}
