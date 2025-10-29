package com.gioconda.electricity.contract.result

import com.gioconda.electricity.model.ComponentEntity

data class ComponentResult(
    val success: Boolean = false,
    val message: String,
    val component: ComponentEntity? = null
)

data class ListComponentResult(
    val success: Boolean,
    val message: String,
    val components: List<String>? = null
)
