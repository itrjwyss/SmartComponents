package com.itrjwyss.smart.data.remote.api

import com.itrjwyss.smart.data.remote.model.response.BaseResponse
import com.itrjwyss.smart.data.remote.model.response.GetComponentsResponse
import retrofit2.Response
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST

interface ComponentApiService {

    companion object {
        private const val COMPONENT_ENDPOINT = "/api/components"
    }

    @GET(COMPONENT_ENDPOINT)
    suspend fun getComponents(@Header("Authorization") token: String): Response<GetComponentsResponse>

    @POST(COMPONENT_ENDPOINT)
    suspend fun addComponent(@Header("Authorization") token: String): Response<BaseResponse>

    @DELETE(COMPONENT_ENDPOINT)
    suspend fun removeComponent(@Header("Authorization") token: String): Response<BaseResponse>
}
