package io.github.evgenark.estimate.data.catalog

import java.math.BigDecimal

data class CatalogItemInput(

    val id: Long? = null,

    val name: String,

    val unitCode: String,

    val packAmount: BigDecimal,

    val packPrice: BigDecimal,

    val measures: List<CatalogMeasureInput> = emptyList()
)

data class CatalogMeasureInput(

    val name: String,

    val factor: BigDecimal
)
