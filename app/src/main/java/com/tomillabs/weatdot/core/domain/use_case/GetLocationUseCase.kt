package com.tomillabs.weatdot.core.domain.use_case

import com.tomillabs.weatdot.core.domain.location.LocationTracker
import com.tomillabs.weatdot.core.domain.model.Coordinates
import javax.inject.Inject

/**
 * Use case responsible for obtaining the device's current physical GPS location.
 */
class GetLocationUseCase @Inject constructor(
    private val locationTracker: LocationTracker
) {
    /**
     * Retrieves the current device location asynchronously.
     *
     * @return The device [Coordinates] if permissions and GPS services are active, or `null` otherwise.
     */
    suspend operator fun invoke(): Coordinates? {
        return locationTracker.getCurrentLocation()
    }
}