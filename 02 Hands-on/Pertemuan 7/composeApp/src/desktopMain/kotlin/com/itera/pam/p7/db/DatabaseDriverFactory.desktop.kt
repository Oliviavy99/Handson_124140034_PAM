
package com.itera.pam.p7.db

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import java.io.File

actual class DatabaseDriverFactory {
    actual fun createDriver(): SqlDriver {
        val databaseFile = File("catatan.db")
        val databaseBaru = !databaseFile.exists()

        val driver: SqlDriver = JdbcSqliteDriver(
            url = "jdbc:sqlite:${databaseFile.absolutePath}"
        )

        if (databaseBaru) {
            AppDatabase.Schema.create(driver)
        }

        return driver
    }
}
