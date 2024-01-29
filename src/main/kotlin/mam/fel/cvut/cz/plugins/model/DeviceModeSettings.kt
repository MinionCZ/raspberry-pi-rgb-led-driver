package mam.fel.cvut.cz.plugins.model

import kotlinx.serialization.Serializable


@Serializable
class SingleColorSettings private constructor(var color: Color = Color(0, 0, 0)) : Savable {
    override fun save() = saveToFile(saveFileName)

    companion object : Readable {
        override val saveFileName: String = "single_color_status.json"
        override fun loadFromFile(): SingleColorSettings =
            loadFromFileOrSaveDefault(saveFileName, SingleColorSettings())
    }
}

@Serializable
class RainbowSettings private constructor(
    var stepDelay: Long = 30,
    var saturation: Double = 1.0,
    var value: Double = 1.0
) : Savable {
    override fun save() = saveToFile(saveFileName)

    companion object : Readable {
        override val saveFileName: String = "rainbow_status.json"
        override fun loadFromFile(): RainbowSettings =
            loadFromFileOrSaveDefault(fileName = saveFileName, RainbowSettings())
    }

}

@Serializable
class HsvColorsTransitionSettings private constructor(
    var colorTransitionTime: Long = 3000,
    var hsvStep: Double = 20.0,
    var saturation: Double = 1.0,
    var value: Double = 1.0
) :
    Savable {
    override fun save() = saveToFile(saveFileName)

    companion object : Readable {
        override val saveFileName: String = "random_colors_transition_status.json"
        override fun loadFromFile(): HsvColorsTransitionSettings =
            loadFromFileOrSaveDefault(saveFileName, HsvColorsTransitionSettings())
    }

}

@Serializable
class HsvColorsPulsingSettings private constructor(
    var colorPulseTime: Long = 3000,
    var hsvStep: Double = 20.0,
    var saturation: Double = 1.0,
    var value: Double = 1.0,
) :
    Savable {
    override fun save() = saveToFile(saveFileName)

    companion object : Readable {
        override val saveFileName: String = "random_colors_pulsing_status.json"
        override fun loadFromFile(): HsvColorsPulsingSettings =
            loadFromFileOrSaveDefault(saveFileName, HsvColorsPulsingSettings())
    }
}

@Serializable
class SelectedColorsTransitionSettings private constructor(
    var colorTransitionTime: Long = 3000,
    var colors: List<Color> = listOf(Color(0, 0, 0), Color(0, 0, 0))
) : Savable {
    override fun save() = saveToFile(saveFileName)

    companion object : Readable {
        override val saveFileName: String = "selected_colors_transition_status.json"
        override fun loadFromFile(): SelectedColorsTransitionSettings =
            loadFromFileOrSaveDefault(saveFileName, SelectedColorsTransitionSettings())
    }

}

@Serializable
class SelectedColorsPulsingSettings private constructor(
    var colorPulseTime: Long = 3000,
    var colors: List<Color> = listOf(Color(0, 0, 0)),
) : Savable {
    override fun save() = saveToFile(saveFileName)

    companion object : Readable {
        override val saveFileName: String = "selected_colors_pulsing_status.json"
        override fun loadFromFile(): SelectedColorsPulsingSettings =
            loadFromFileOrSaveDefault(saveFileName, SelectedColorsPulsingSettings())
    }
}






