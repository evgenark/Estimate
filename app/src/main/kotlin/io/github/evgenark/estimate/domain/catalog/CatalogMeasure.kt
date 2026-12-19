package io.github.evgenark.estimate.domain.catalog

import java.math.BigDecimal

data class CatalogMeasure(
    val name: String,
    val factor: BigDecimal
)
