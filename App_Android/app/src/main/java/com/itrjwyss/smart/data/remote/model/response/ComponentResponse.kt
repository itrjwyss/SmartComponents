package com.itrjwyss.smart.data.remote.model.response

data class GetComponentsResponse(
    val success: Boolean,
    val message: String,
    val components: List<String>
)
