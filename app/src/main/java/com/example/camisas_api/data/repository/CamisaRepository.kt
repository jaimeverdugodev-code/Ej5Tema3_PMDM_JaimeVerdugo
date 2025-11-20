package com.example.camisas_api.data.repository

import com.example.camisas_api.data.remote.datasource.CamisaRemoteDataSource
import com.example.camisas_api.model.domain.Camisa
import com.example.camisas_api.model.mapper.toDomain
import com.example.camisas_api.model.mapper.toDto

class CamisaRepository(
    private val remote: CamisaRemoteDataSource
) {

    suspend fun getCamisas(): List<Camisa> {
        return remote.getCamisas().map { it.toDomain() }
    }

    suspend fun addCamisa(camisa: Camisa): Camisa {
        return remote.addCamisa(camisa.toDto()).toDomain()
    }

    suspend fun updateCamisa(camisa: Camisa): Camisa {
        return remote.updateCamisa(camisa.id, camisa.toDto()).toDomain()
    }

    suspend fun deleteCamisa(id: Int) {
        remote.deleteCamisa(id)
    }
}
