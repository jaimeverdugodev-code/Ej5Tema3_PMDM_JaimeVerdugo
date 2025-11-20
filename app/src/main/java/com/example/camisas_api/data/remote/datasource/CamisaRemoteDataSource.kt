package com.example.camisas_api.data.remote.datasource

import com.example.camisas_api.data.remote.api.CamisaApiService
import com.example.camisas_api.model.dto.CamisasDto

class CamisaRemoteDataSource(
    private val api: CamisaApiService
) {

    suspend fun getCamisas(): List<CamisasDto> = api.getCamisas()

    suspend fun addCamisa(camisa: CamisasDto): CamisasDto =
        api.addCamisa(camisa)

    suspend fun updateCamisa(id: Int, camisa: CamisasDto): CamisasDto =
        api.updateCamisa(id, camisa)

    suspend fun deleteCamisa(id: Int) {
        api.deleteCamisa(id)
    }
}
