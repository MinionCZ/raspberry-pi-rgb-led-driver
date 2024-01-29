package mam.fel.cvut.cz.dto

import io.ktor.server.plugins.requestvalidation.ValidationResult
import mam.fel.cvut.cz.exceptions.BadRequestException

fun interface Validateble {
    fun validate(): ValidationResult
    fun Int.validateAcceptableRange(paramName: String, range: IntRange) {
        if (this !in range) {
            throw BadRequestException(
                "Color parameter with name $paramName must be inside range $range but was $this"
            )
        }
    }
}