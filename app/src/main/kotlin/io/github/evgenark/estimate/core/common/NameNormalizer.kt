package io.github.evgenark.estimate.core.common

import java.util.Locale

object NameNormalizer {

    private const val MAX_NAME_LENGTH = 200

    /**
     * Нормализует отображаемое название:
     * убирает пробелы по краям и объединяет повторяющиеся пробелы.
     */
    fun normalizeDisplayName(value: String): String {
        return value.trim().replace(Regex("\\s+"), " ")
    }

    /**
     * Создаёт название для поиска и проверки дубликатов.
     */
    fun normalizeName(value: String): String {
        return normalizeDisplayName(value).lowercase(Locale.ROOT)
    }

    /**
     * Проверяет допустимость названия.
     */
    fun isValidName(value: String): Boolean {
        if (value.any { it.isISOControl() }) {
            return false
        }

        val normalized = normalizeDisplayName(value)

        return normalized.isNotEmpty() &&
            normalized.length <= MAX_NAME_LENGTH
    }
}
