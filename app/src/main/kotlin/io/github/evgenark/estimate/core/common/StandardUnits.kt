package io.github.evgenark.estimate.core.common

import java.math.BigDecimal

enum class UnitDimension {
    COUNT,
    MASS,
    VOLUME,
    LENGTH,
    AREA,
    TIME
}

data class StandardUnit(
    val code: String,
    val dimension: UnitDimension,
    val factor: BigDecimal
)

object StandardUnits {

    private fun unit(
        code: String,
        dimension: UnitDimension,
        factor: String
    ) = StandardUnit(
        code = code,
        dimension = dimension,
        factor = BigDecimal(factor)
    )

    val all = listOf(
        // Количество
        unit("pcs", UnitDimension.COUNT, "1"),

        // Масса: базовая единица — грамм
        unit("mg", UnitDimension.MASS, "0.001"),
        unit("g", UnitDimension.MASS, "1"),
        unit("kg", UnitDimension.MASS, "1000"),
        unit("t", UnitDimension.MASS, "1000000"),

        // Объём: базовая единица — литр
        unit("ml", UnitDimension.VOLUME, "0.001"),
        unit("l", UnitDimension.VOLUME, "1"),
        unit("m3", UnitDimension.VOLUME, "1000"),

        // Длина: базовая единица — метр
        unit("mm", UnitDimension.LENGTH, "0.001"),
        unit("cm", UnitDimension.LENGTH, "0.01"),
        unit("m", UnitDimension.LENGTH, "1"),
        unit("km", UnitDimension.LENGTH, "1000"),

        // Площадь: базовая единица — квадратный метр
        unit("cm2", UnitDimension.AREA, "0.0001"),
        unit("m2", UnitDimension.AREA, "1"),

        // Время: базовая единица — минута
        unit("min", UnitDimension.TIME, "1"),
        unit("h", UnitDimension.TIME, "60"),
        unit("day", UnitDimension.TIME, "1440")
    )

    private val unitsByCode = all.associateBy { it.code }

    private val baseUnitNames = mapOf(
        "pcs" to listOf("шт", "штука", "штуки", "piece", "pieces"),
        "mg" to listOf("мг", "миллиграмм", "milligram"),
        "g" to listOf("г", "грамм", "gram"),
        "kg" to listOf("кг", "килограмм", "kilogram"),
        "t" to listOf("т", "тонна", "ton", "tonne"),
        "ml" to listOf("мл", "миллилитр", "milliliter", "millilitre"),
        "l" to listOf("л", "литр", "liter", "litre"),
        "m3" to listOf("м³", "м3", "кубометр", "cubic meter", "cubic metre"),
        "mm" to listOf("мм", "миллиметр", "millimeter", "millimetre"),
        "cm" to listOf("см", "сантиметр", "centimeter", "centimetre"),
        "m" to listOf("м", "метр", "meter", "metre"),
        "km" to listOf("км", "километр", "kilometer", "kilometre"),
        "cm2" to listOf("см²", "см2", "квадратный сантиметр", "square centimeter", "square centimetre"),
        "m2" to listOf("м²", "м2", "квадратный метр", "square meter", "square metre"),
        "min" to listOf("мин", "минута", "минуты", "minute", "minutes"),
        "h" to listOf("ч", "час", "часа", "hour", "hours"),
        "day" to listOf("д", "день", "сутки", "day", "days")
    )

    fun isBaseUnitName(name: String): Boolean {
        val normalized = NameNormalizer.normalizeName(name)

        return baseUnitNames.values.any { names ->
            names.any { NameNormalizer.normalizeName(it) == normalized }
        }
    }

    fun find(code: String): StandardUnit? {
        return unitsByCode[code]
    }

    fun isValid(code: String): Boolean {
        return code in unitsByCode
    }

    fun areCompatible(firstCode: String, secondCode: String): Boolean {
        val first = find(firstCode) ?: return false
        val second = find(secondCode) ?: return false

        return first.dimension == second.dimension
    }

    fun convert(
        value: BigDecimal,
        fromCode: String,
        toCode: String
    ): BigDecimal? {
        val from = find(fromCode) ?: return null
        val to = find(toCode) ?: return null

        if (from.dimension != to.dimension) {
            return null
        }

        return value.multiply(from.factor)
            .divide(to.factor, DecimalUtils.MATH_CONTEXT)
    }
}
