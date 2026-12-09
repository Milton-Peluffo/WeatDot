package com.tomillabs.weatdot.core.data.repository

import android.net.http.HttpException
import android.os.Build
import androidx.annotation.RequiresExtension
import com.tomillabs.weatdot.core.data.dao.WeatherDao
import com.tomillabs.weatdot.core.data.mapper.toWeatherEntity
import com.tomillabs.weatdot.core.data.mapper.toWeatherInfo
import com.tomillabs.weatdot.core.data.remote.WeatherApi
import com.tomillabs.weatdot.core.domain.model.NetWorkException
import com.tomillabs.weatdot.core.domain.model.WeatherInfo
import com.tomillabs.weatdot.core.domain.repository.WeatherRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.net.ConnectException
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import javax.inject.Inject

class WeatherRepositoryImpl @Inject constructor(
    private val api: WeatherApi,
    private val dao: WeatherDao
) : WeatherRepository {

    override fun getWeatherFlow(): Flow<WeatherInfo?> {
        return dao.getWeatherFlow().map { entity ->
            entity?.toWeatherInfo()
        }
    }

    @RequiresExtension(extension = Build.VERSION_CODES.S, version = 7)
    override suspend fun fetchAndCacheWeather(
        lat: Double,
        long: Double,
        cityName: String,
        countryName: String
    ): Result<Unit> {
        return try {
            val responseDto = api.getWeatherData(latitude = lat, longitude = long)
            val entity = responseDto.toWeatherEntity(cityName = cityName, countryName = countryName)
            dao.upsertWeather(entity)
            Result.success(Unit)
        } catch (e: UnknownHostException) {
            Result.failure(NetWorkException.NoInternetConnection)
        } catch (e: ConnectException) {
            Result.failure(NetWorkException.NoInternetConnection)
        } catch (e: SocketTimeoutException) {
            Result.failure(NetWorkException.Timeout)
        } catch (e: HttpException) {
            Result.failure(NetWorkException.ServerError)
        } catch (e: Exception) {
            Result.failure(NetWorkException.UknowError)
        }
    }
}