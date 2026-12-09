package com.tomillabs.weatdot.core.domain.model

/**
 * Domain model representing pure geographic coordinates (latitude and longitude).
 *
 * Fully decouples the domain layer from the platform-specific [android.location.Location] class.
 *
 * @property latitude Geographic latitude coordinate.
 * @property longitude Geographic longitude coordinate.
 */
data class Coordinates(
    val latitude: Double,
    val longitude: Double
)