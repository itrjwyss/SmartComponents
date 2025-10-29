package com.gioconda.electricity.contract.request

import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Size

data class RegisterRequest(
    @field:NotBlank(message = "El correo electrónico es requerido")
    @field:Email(message = "El correo electrónico no es válido.")
    var email: String?,

    @field:NotNull(message = "La contraseña es requerida.")
    @field:Size(min = 8, message = "La contraseña debe tener al menos 8 caracteres.")
    var password: String?,

    @field:NotNull(message = "El nombre es requerido.")
    @field:Size(min = 2, max = 100, message = "El nombre debe tener entre 2 y 100 caracteres.")
    var name: String?
)

data class LoginRequest(
    @field:NotBlank(message = "El correo electrónico es requerido.")
    @field:Email(message = "El correo electrónico no es válido.")
    var email: String?,

    @field:NotBlank(message = "La contraseña es requerida.")
    var password: String?
)

data class RecoverPasswordRequest(
    @field:NotBlank(message = "El correo electrónico es requerido.")
    @field:Email(message = "El correo electrónico no es válido.")
    var email: String?
)
