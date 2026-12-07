package com.tomildev.weatdot.core.domain.location

import com.tomildev.weatdot.core.domain.model.Coordinates

/**
 * Domain interface for retrieving device location coordinates.
 */

interface LocationTracker {
    suspend fun getCurrentLocation(): Coordinates?
}