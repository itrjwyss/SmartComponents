package com.gioconda.electricity.contract.request

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size

data class AddComponentRequest(
    @field:NotBlank(message = "El código del componente es requerido.")
    @field:Size(min = 12, max = 12, message = "El código del componente debe tener exactamente 12 caracteres.")
    var code: String?
)

data class RemoveComponentRequest(
    @field:NotBlank(message = "El código del componente es requerido.")
    @field:Size(min = 12, max = 12, message = "El código del componente debe tener exactamente 12 caracteres.")
    var code: String?
)
