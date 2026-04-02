package com.example.compose_clean_architecture.core.error

import retrofit2.HttpException
import java.io.IOException
import java.net.SocketTimeoutException

sealed class ResponseError : Exception() {
    object BadResponse : ResponseError()
    object NotFound : ResponseError()
    object UnAuthorized : ResponseError()
    object NoInternetConnection : ResponseError()
    object UnExpected : ResponseError()
    object SendTimeOut : ResponseError()
    object ConnectionTimeOut : ResponseError()
    object ReceiveTimeOut : ResponseError()
    object Cancel : ResponseError()
    object Unknown : ResponseError()
    object Conflict : ResponseError()
    object UnProcessable : ResponseError()
    object TooManyRequest : ResponseError()
    object InternalServerError : ResponseError()
    object BadGetWay : ResponseError()
    data class ErrorWithMessage(val errorMessage: String) : ResponseError()

    companion object {
        fun from(throwable: Throwable): ResponseError {
            return when (throwable) {
                is ResponseError -> throwable
                is HttpException -> {
                    when (throwable.code()) {
                        400 -> BadResponse
                        401 -> UnAuthorized
                        404 -> NotFound
                        409 -> Conflict
                        422 -> UnProcessable
                        429 -> TooManyRequest
                        500 -> InternalServerError
                        502 -> BadGetWay
                        else -> UnExpected
                    }
                }
                is SocketTimeoutException -> ConnectionTimeOut
                is IOException -> NoInternetConnection
                else -> throwable.message?.let { ErrorWithMessage(it) } ?: UnExpected
            }
        }
    }
}
