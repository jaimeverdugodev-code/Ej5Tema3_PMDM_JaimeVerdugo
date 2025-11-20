package com.example.camisas_api.data.remote.api

import com.example.camisas_api.model.dto.CamisasDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface CamisaApiService {

    @GET("camisas")
    suspend fun getCamisas(): List<CamisasDto>

    @POST("camisas")
    suspend fun addCamisa(@Body camisa: CamisasDto): CamisasDto

    @PUT("camisas/{id}")
    suspend fun updateCamisa(
        @Path("id") id: Int,
        @Body camisa: CamisasDto
    ): CamisasDto

    @DELETE("camisas/{id}")
    suspend fun deleteCamisa(@Path("id") id: Int): Response<Unit>
}
