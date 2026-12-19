package io.github.evgenark.estimate.data.catalog

sealed interface CatalogSaveResult {

    data class Success(
        val id: Long
    ) : CatalogSaveResult

    data object InvalidName : CatalogSaveResult

    data object DuplicateName : CatalogSaveResult

    data object InvalidUnit : CatalogSaveResult

    data object InvalidPackAmount : CatalogSaveResult

    data object InvalidPrice : CatalogSaveResult

    data object InvalidMeasure : CatalogSaveResult

    data object DuplicateMeasure : CatalogSaveResult

    data object NotFound : CatalogSaveResult
}

sealed interface CatalogDeleteResult {

    data object Success : CatalogDeleteResult

    data object NotFound : CatalogDeleteResult

    data object InUse : CatalogDeleteResult
}
