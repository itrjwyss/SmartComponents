package com.gioconda.electricity.model

import jakarta.persistence.CascadeType
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.JoinColumn
import jakarta.persistence.OneToOne
import jakarta.persistence.Table

@Entity
@Table(name = "users")
class UserEntity(
    @Column(length = 100, nullable = false, unique = true)
    var email: String,

    @Column(length = 100, nullable = false)
    var password: String,

    @Column(length = 100, nullable = false)
    var name: String,

    @Column(columnDefinition = "BOOLEAN DEFAULT true")
    var status: Boolean = true,

    @OneToOne(mappedBy = "user", cascade = [CascadeType.ALL])
    @JoinColumn(name = "permission_id", nullable = false)
    var permission: PermissionEntity? = null
) : GenericEntity()
