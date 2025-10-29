package com.gioconda.electricity.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.JoinColumn
import jakarta.persistence.OneToOne
import jakarta.persistence.Table

@Entity
@Table(name = "permissions")
class PermissionEntity(
    @Column(columnDefinition = "BOOLEAN DEFAULT false")
    var componentsAccess: Boolean = false,

    @Column(columnDefinition = "BOOLEAN DEFAULT false")
    var usersAccess: Boolean = false,

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
    var user: UserEntity
) : GenericEntity()
