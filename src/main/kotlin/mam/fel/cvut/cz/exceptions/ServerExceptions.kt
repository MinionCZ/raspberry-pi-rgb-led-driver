package mam.fel.cvut.cz.exceptions

import io.ktor.http.HttpStatusCode
import io.netty.handler.codec.http.HttpResponseStatus


abstract class BaseServerException(
    override val message: String?,
    override val cause: Throwable? = null,
    val status: HttpStatusCode
) : Exception(message = message, cause = cause)


class BadRequestException(override val message: String?, override val cause: Throwable? = null) :
    BaseServerException(status = HttpStatusCode.BadRequest, message = message)


