package com.example.compose_clean_architecture.core.module

import com.google.gson.Gson
import com.google.gson.GsonBuilder
import org.koin.core.annotation.ComponentScan
import org.koin.core.annotation.Module
import org.koin.core.annotation.Single

@Module
@ComponentScan("com.example.compose_clean_architecture")
class AppModule {

    @Single
    fun provideGson(): Gson {
        return GsonBuilder()
            .setLenient()
            .create()
    }
}
