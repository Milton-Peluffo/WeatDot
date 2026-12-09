package com.tomillabs.weatdot.core.domain.model

/**
 * Domain exceptions representing specific network failures.
 */
sealed class NetWorkException : Exception() {
    object NoInternetConnection : NetWorkException()
    object Timeout : NetWorkException()
    object UknowError : NetWorkException()
    object ServerError : NetWorkException()
}