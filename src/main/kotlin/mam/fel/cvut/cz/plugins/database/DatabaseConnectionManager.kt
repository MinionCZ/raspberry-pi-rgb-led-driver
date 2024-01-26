package mam.fel.cvut.cz.plugins.database

import io.ktor.server.config.ApplicationConfig
import kotlinx.coroutines.Dispatchers
import org.jetbrains.exposed.sql.Database
import org.jetbrains.exposed.sql.transactions.experimental.newSuspendedTransaction
import com.zaxxer.hikari.HikariConfig
import com.zaxxer.hikari.HikariDataSource
import io.ktor.server.application.Application
import javax.sql.DataSource

object DatabaseConnectionManager {
    fun init(config: ApplicationConfig) {
        val username = config.property("database.user").getString()
        val password = config.property("database.password").getString()
        val jdbcURL = config.property("database.jdbcURL").getString()
        val driverClassName = config.property("database.driverClassName").getString()
        Database.connect(createHikariDataSource(jdbcURL, driverClassName, username, password))
    }


    private fun createHikariDataSource(
        url: String,
        driver: String,
        username: String,
        password: String,
    ): DataSource {
        val config = HikariConfig().apply {
            driverClassName = driver
            jdbcUrl = url
            maximumPoolSize = 3
            isAutoCommit = false
            transactionIsolation = "TRANSACTION_REPEATABLE_READ"
        }
        config.password = password
        config.username = username
        config.validate()
        return HikariDataSource(config)
    }

    suspend fun <T> query(block: suspend () -> T): T =
        newSuspendedTransaction(Dispatchers.IO) { block() }
}

fun Application.configDatabase(config: ApplicationConfig) = DatabaseConnectionManager.init(config)
