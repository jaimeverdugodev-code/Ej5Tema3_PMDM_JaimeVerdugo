package com.example.camisas_api.di

import com.example.camisas_api.data.remote.api.CamisaApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import com.example.camisas_api.data.remote.datasource.CamisaRemoteDataSource
import com.example.camisas_api.data.repository.CamisaRepository
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideCamisaRemoteDataSource(
        apiService: CamisaApiService
    ): CamisaRemoteDataSource {
        return CamisaRemoteDataSource(apiService)
    }

    @Provides
    @Singleton
    fun provideCamisaRepository(
        remoteDataSource: CamisaRemoteDataSource
    ): CamisaRepository {
        return CamisaRepository(remoteDataSource)
    }
}
