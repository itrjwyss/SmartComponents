package com.gioconda.electricity.contract.response

data class GetComponentResponse(
    val success: Boolean = false,
    val message: String,
    val components: List<String>? = null
)
