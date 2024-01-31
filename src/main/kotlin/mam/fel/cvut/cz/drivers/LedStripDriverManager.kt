package mam.fel.cvut.cz.drivers

import cz.fel.mam.ws2812.led.driver.Ws2812DriversManager
import cz.fel.mam.ws2812.led.driver.Ws2812Driver
import io.ktor.server.application.ApplicationEnvironment
import java.util.concurrent.Executors
import java.util.concurrent.ThreadPoolExecutor
import mam.fel.cvut.cz.model.DeviceMode
import mam.fel.cvut.cz.model.ProgramSettings


class LedStripDriverManager private constructor(
    private var programSettings: ProgramSettings,
    private val ws2812Driver: Ws2812Driver,
) {
    private val executor = Thread(loop())
    private val lock = Any()
    private var ledStripDriver: LedStripDriver

    init {
        synchronized(lock) {
            ledStripDriver = buildDriverForMode(programSettings.activeMode)
        }
        executor.priority = Thread.NORM_PRIORITY
        executor.start()
    }

    private fun loop() = Runnable {
        while (true) {

            val ledStripPayload = synchronized(lock) {
                ledStripDriver.createPayloadForDriver()
            }
            if (ledStripPayload.sendPayloadToStrip) {
                ws2812Driver.updateStripColors(ledStripPayload.payload)
                while (Thread.interrupted()) {
                    ws2812Driver.updateStripColors(ledStripPayload.payload)
                }
            }
            Thread.yield()
            Thread.sleep(1)
        }
    }

    fun updateSettings(programSettings: ProgramSettings) {
        fun updateWs2812Driver() {
            if (ws2812Driver.numberOfLeds != programSettings.numberOfLeds) {
                synchronized(lock) {
                    ws2812Driver.numberOfLeds = programSettings.numberOfLeds
                }
            }
        }
        this.programSettings = programSettings
        updateWs2812Driver()
        synchronized(lock) {
            ledStripDriver = buildDriverForMode(this.programSettings.activeMode)
        }
    }

    fun updateActualModeSettingsIfItIsSelected(updatedSettingsMode: DeviceMode) {
        if (this.programSettings.activeMode == updatedSettingsMode) {
            synchronized(lock) {
                ledStripDriver = buildDriverForMode(deviceMode = this.programSettings.activeMode)
            }
        }
    }


    companion object {
        private var INSTANCE: LedStripDriverManager? = null
        val instance: LedStripDriverManager
            get() = INSTANCE ?: throw IllegalStateException("Accessing instance before initialization")

        fun init(environment: ApplicationEnvironment) {
            require(INSTANCE == null) {
                "Instance is already initialized"
            }
            val spiDeviceName = environment.config.property("device.spiDriver.device").getString()
            val settings = ProgramSettings.loadFromFile()
            INSTANCE = LedStripDriverManager(
                settings,
                Ws2812DriversManager.createDriverInstance(spiDeviceName, settings.numberOfLeds)
            )
        }
    }
}