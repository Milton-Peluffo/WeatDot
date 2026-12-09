package com.tomillabs.weatdot.core.di

import com.tomillabs.weatdot.core.data.remote.ApiConstants
import com.tomillabs.weatdot.core.data.remote.GeocodingApi
import com.tomillabs.weatdot.core.data.remote.WeatherApi
import com.tomillabs.weatdot.core.data.repository.LocationRepositoryImpl
import com.tomillabs.weatdot.core.data.repository.WeatherRepositoryImpl
import com.tomillabs.weatdot.core.domain.repository.LocationRepository
import com.tomillabs.weatdot.core.domain.repository.WeatherRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {

    @Binds
    @Singleton
    abstract fun bindLocationRepository(
        locationRepositoryImpl: LocationRepositoryImpl
    ): LocationRepository

    @Binds
    @Singleton
    abstract fun bindWeatherRepository(
        weatherRepositoryImpl: WeatherRepositoryImpl
    ): WeatherRepository

    companion object {
        @Provides
        @Singleton
        fun provideGeocodingApi(): GeocodingApi {
            return Retrofit.Builder()
                .baseUrl(ApiConstants.GEO_CODING_BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(GeocodingApi::class.java)
        }

        @Provides
        @Singleton
        fun provideWeatherApi(): WeatherApi {
            return Retrofit.Builder()
                .baseUrl(ApiConstants.BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(WeatherApi::class.java)
        }
    }
}