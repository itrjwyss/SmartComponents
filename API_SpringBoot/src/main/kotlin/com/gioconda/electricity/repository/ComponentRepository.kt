package com.gioconda.electricity.repository

import com.gioconda.electricity.model.ComponentEntity
import org.springframework.data.repository.CrudRepository

interface ComponentRepository : CrudRepository<ComponentEntity, Long> {

    fun findAllByUserIdAndStatusTrue(userId: Long): List<ComponentEntity>

    fun findByCodeAndUserId(code: String, userId: Long): ComponentEntity?
}
