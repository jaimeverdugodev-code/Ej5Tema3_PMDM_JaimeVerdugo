package com.example.camisas_api.model.error

import java.io.IOException

/**
 * Represents the possible errors that can occur during an API call.
 */
sealed class ApiError {
    /**
     * Represents an HTTP error (4xx or 5xx response).
     * @param code The HTTP status code.
     * @param message The error message from the server.
     */
    data class HttpError(val code: Int, val message: String) : ApiError()

    /**
     * Represents a network error, such as a connection timeout or no internet access.
     * @param cause The underlying [IOException].
     */
    data class NetworkError(val cause: IOException) : ApiError()

    /**
     * Represents an unexpected error, such as a parsing issue or another exception.
     * @param cause The underlying [Throwable].
     */
    data class UnknownError(val cause: Throwable) : ApiError()
}
