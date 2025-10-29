package com.gioconda.electricity.repository

import com.gioconda.electricity.model.UserEntity
import org.springframework.data.repository.CrudRepository

interface UserRepository : CrudRepository<UserEntity, Long> {

    fun existsByEmail(email: String): Boolean

    fun findByEmailAndPassword(email: String, password: String): UserEntity?
}
