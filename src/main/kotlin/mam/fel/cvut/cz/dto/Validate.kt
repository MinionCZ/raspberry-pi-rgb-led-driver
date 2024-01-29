package mam.fel.cvut.cz.dto

import io.ktor.server.plugins.requestvalidation.ValidationResult
import mam.fel.cvut.cz.exceptions.BadRequestException

fun interface Validate {
    fun validate(): ValidationResult

    fun Int.validateAcceptableRange(paramName: String, range: IntRange) {
        if (this !in range) {
            throw BadRequestException(
                "Parameter with name $paramName must be inside range $range but was $this"
            )
        }
    }

    fun Double.validateAcceptableRange(paramName: String, range: ClosedRange<Double>) {
        if (this !in range) {
            throw BadRequestException(
                "Parameter with name $paramName must be inside range $range but was $this"
            )
        }
    }

    fun Double.validateAcceptableRange(paramName: String, range: OpenEndRange<Double>) {
        if (this !in range) {
            throw BadRequestException(
                "Parameter with name $paramName must be inside range $range but was $this"
            )
        }
    }

    fun Long.mustBePositive(paramName: String) {
        if (this <= 0) {
            throw BadRequestException("Parameter with name $paramName must be positive, but was $this")
        }
    }


    fun <T> Collection<T>.validateMinimalSize(paramName: String, minLength: Int) {
        if (this.size < minLength) {
            throw BadRequestException("Collection with name $paramName must have at least $minLength elements, but had ${this.size}")
        }
    }

}