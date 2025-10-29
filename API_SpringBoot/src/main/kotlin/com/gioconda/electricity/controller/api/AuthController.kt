package com.gioconda.electricity.controller.api

import com.gioconda.electricity.config.JsonParser
import com.gioconda.electricity.contract.request.LoginRequest
import com.gioconda.electricity.contract.request.RegisterRequest
import com.gioconda.electricity.contract.response.BaseResponse
import com.gioconda.electricity.security.AESEncryption
import com.gioconda.electricity.service.UserService
import jakarta.validation.Valid
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/auth")
class AuthController(
    private val userService: UserService,
    aesEncryption: AESEncryption,
    jsonParser: JsonParser
) : BaseController(aesEncryption, jsonParser) {

    @PostMapping("/register")
    fun register(
        @Valid @RequestBody request: RegisterRequest
    ): ResponseEntity<BaseResponse> {
        val result = userService.registerUser(
            email = request.email!!,
            password = request.password!!,
            name = request.name!!,
            componentsAccess = true
        )

        return if (result.success) {
            returnTokenResponse(result)
        } else {
            returnOkResponse(message = result.message)
        }
    }

    @PostMapping("/login")
    fun login(
        @Valid @RequestBody request: LoginRequest
    ): ResponseEntity<BaseResponse> {
        val result = userService.login(
            email = request.email!!,
            password = request.password!!
        )

        return if (result.success) {
            returnTokenResponse(result)
        } else {
            returnOkResponse(message = result.message)
        }
    }
}
