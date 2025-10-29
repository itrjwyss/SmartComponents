package com.gioconda.electricity.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table

@Entity
@Table(name = "components")
class ComponentEntity(
    @Column(length = 12, nullable = false, unique = true)
    var code: String,

    @Column(columnDefinition = "BOOLEAN DEFAULT true")
    var status: Boolean = true,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    var user: UserEntity
) : GenericEntity()
