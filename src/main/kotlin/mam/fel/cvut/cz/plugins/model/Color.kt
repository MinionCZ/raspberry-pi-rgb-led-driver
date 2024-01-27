package mam.fel.cvut.cz.plugins.model

import kotlinx.serialization.Serializable

@Serializable
open class Color(val name: String, val red: Int, val green: Int, val blue: Int)

