package com.mibanca.com.di

import com.mibanca.com.data.repository.BancaRepositoryImpl
import com.mibanca.com.domain.repository.BancaRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {

    @Binds
    @Singleton
    abstract fun bindRepository(
        impl: BancaRepositoryImpl
    ): BancaRepository
}
