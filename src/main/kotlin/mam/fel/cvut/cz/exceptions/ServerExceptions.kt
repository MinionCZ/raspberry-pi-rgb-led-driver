package mam.fel.cvut.cz.exceptions

import io.ktor.http.HttpStatusCode


abstract class BaseServerException(
    override val message: String?,
    override val cause: Throwable? = null,
    val status: HttpStatusCode
) : Exception(message, cause)


class BadRequestException(override val message: String?, override val cause: Throwable? = null) :
    BaseServerException(status = HttpStatusCode.BadRequest, message = message)


