package mam.fel.cvut.cz.dto

fun interface SerializableToDto<T> {
    fun toDto(): T
}

fun interface SerializableToModel<T> {
    fun toModel(): T
}
