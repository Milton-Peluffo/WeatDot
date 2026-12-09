package com.tomillabs.weatdot.core.domain.location

import com.tomillabs.weatdot.core.domain.model.Coordinates

/**
 * Domain interface for retrieving device location coordinates.
 */

interface LocationTracker {
    suspend fun getCurrentLocation(): Coordinates?
}