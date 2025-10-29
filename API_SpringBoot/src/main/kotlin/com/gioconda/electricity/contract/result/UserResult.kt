package com.gioconda.electricity.contract.result

import com.gioconda.electricity.model.UserEntity

data class UserResult(
    val success: Boolean = false,
    val message: String,
    val user: UserEntity? = null
)
