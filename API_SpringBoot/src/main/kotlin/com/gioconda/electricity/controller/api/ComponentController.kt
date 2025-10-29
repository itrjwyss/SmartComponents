package com.gioconda.electricity.controller.api

import com.gioconda.electricity.config.JsonParser
import com.gioconda.electricity.contract.request.AddComponentRequest
import com.gioconda.electricity.contract.request.RemoveComponentRequest
import com.gioconda.electricity.contract.response.BaseResponse
import com.gioconda.electricity.contract.response.GetComponentResponse
import com.gioconda.electricity.contract.token.ApiToken
import com.gioconda.electricity.security.AESEncryption
import com.gioconda.electricity.service.ComponentService
import jakarta.validation.Valid
import org.springframework.http.HttpHeaders
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestHeader
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/components")
class ComponentController(
    private val componentService: ComponentService,
    aesEncryption: AESEncryption,
    jsonParser: JsonParser
) : BaseController(aesEncryption, jsonParser) {

    private fun getResponse(
        success: Boolean = false,
        message: String,
        components: List<String>? = null
    ) = ResponseEntity
        .ok()
        .body(
            GetComponentResponse(
                success = success,
                message = message,
                components = components
            )
        )

    @GetMapping("", "/")
    fun getComponents(
        @RequestHeader(HttpHeaders.AUTHORIZATION) authHeader: String
    ): ResponseEntity<GetComponentResponse> {
        val decrypted = aesEncryption.decrypt(authHeader)
        val apiToken = jsonParser.parseStrToObject(decrypted, ApiToken::class.java)
        val userId = apiToken?.affiliation
            ?: return getResponse(message = "Información inválida para procesar petición.")

        val result = componentService.getActiveComponents(userId)
        return getResponse(
            success = result.success,
            message = result.message,
            components = result.components
        )
    }

    @PostMapping("", "/")
    fun addComponent(
        @RequestHeader(HttpHeaders.AUTHORIZATION) authHeader: String,
        @Valid @RequestBody request: AddComponentRequest
    ): ResponseEntity<BaseResponse> {
        val decrypted = aesEncryption.decrypt(authHeader)
        val apiToken = jsonParser.parseStrToObject(decrypted, ApiToken::class.java)
        val userId = apiToken?.affiliation
            ?: return returnOkResponse(message = "Información inválida para procesar petición.")

        val code = request.code
            ?: return returnOkResponse(message = "El código del componente es requerido.")

        val result = componentService.addComponent(userId, code)

        return returnOkResponse(
            success = result.success,
            message = result.message
        )
    }

    @DeleteMapping("", "/")
    fun removeComponent(
        @RequestHeader(HttpHeaders.AUTHORIZATION) authHeader: String,
        @Valid @RequestBody request: RemoveComponentRequest
    ): ResponseEntity<BaseResponse> {
        val decrypted = aesEncryption.decrypt(authHeader)
        val apiToken = jsonParser.parseStrToObject(decrypted, ApiToken::class.java)
        val userId = apiToken?.affiliation
            ?: return returnOkResponse(message = "Información inválida para procesar petición.")

        val code = request.code
            ?: return returnOkResponse(message = "El código del componente es requerido.")

        val result = componentService.removeComponent(userId, code)

        return returnOkResponse(
            success = result.success,
            message = result.message
        )
    }
}
