package mam.fel.cvut.cz.exceptions

import io.ktor.http.HttpStatusCode
import io.ktor.server.plugins.BadRequestException
import java.time.LocalDateTime
import kotlinx.serialization.Serializable


abstract class BaseServerException(
    override val message: String,
    override val cause: Throwable? = null,
    val status: HttpStatusCode
) : Exception(message, cause) {
    fun toDto(): ExceptionBodyWrapper = ExceptionBodyWrapper(message, status.description)
}


class BadRequestException(override val message: String, override val cause: Throwable? = null) :
    BaseServerException(status = HttpStatusCode.BadRequest, message = message)

@Serializable
data class ExceptionBodyWrapper(
    val message: String,
    val status: String,
) {
    val eventTimestamp: String = LocalDateTime.now().toString()
}


fun BadRequestException.toDto() = ExceptionBodyWrapper(this.message ?: "", HttpStatusCode.BadRequest.description)