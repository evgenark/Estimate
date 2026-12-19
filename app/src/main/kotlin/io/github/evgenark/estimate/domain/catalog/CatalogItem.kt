package io.github.evgenark.estimate.domain.catalog

import java.math.BigDecimal

data class CatalogItem(
    val id: Long,
    val uuid: String,
    val name: String,
    val unitCode: String,
    val packAmount: BigDecimal,
    val packPrice: BigDecimal,
    val baseUnitPrice: BigDecimal,
    val measures: List<CatalogMeasure>,
    val createdAt: Long,
    val updatedAt: Long
)
