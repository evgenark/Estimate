package io.github.evgenark.estimate.core.common

import java.text.DateFormat
import java.util.Date
import java.util.Locale

object DateTimeUtils {

    /**
     * Возвращает текущее время в миллисекундах Unix time.
     */
    fun now(): Long {
        return System.currentTimeMillis()
    }

    /**
     * Форматирует дату и время с учётом системной локали.
     */
    fun formatDateTime(timestamp: Long): String {
        val formatter = DateFormat.getDateTimeInstance(
            DateFormat.MEDIUM,
            DateFormat.SHORT,
            Locale.getDefault()
        )

        return formatter.format(Date(timestamp))
    }

    /**
     * Форматирует только дату с учётом системной локали.
     */
    fun formatDate(timestamp: Long): String {
        val formatter = DateFormat.getDateInstance(
            DateFormat.MEDIUM,
            Locale.getDefault()
        )

        return formatter.format(Date(timestamp))
    }
}
