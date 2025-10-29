package com.gioconda.electricity.controller.api

import com.gioconda.electricity.config.JsonParser
import com.gioconda.electricity.contract.response.BaseResponse
import com.gioconda.electricity.contract.result.UserResult
import com.gioconda.electricity.contract.token.ApiToken
import com.gioconda.electricity.security.AESEncryption
import org.springframework.http.HttpHeaders
import org.springframework.http.ResponseEntity

open class BaseController(
    val aesEncryption: AESEncryption,
    val jsonParser: JsonParser
) {

    fun returnTokenResponse(result: UserResult) = ResponseEntity
        .ok()
        .header(
            HttpHeaders.AUTHORIZATION,
            aesEncryption.encrypt(
                jsonParser.parseObjectToStr(
                    ApiToken(
                        createdAt = System.currentTimeMillis(),
                        affiliation = result.user?.id ?: -1
                    )
                )
            )
        )
        .body(
            BaseResponse(
                success = result.success,
                message = result.message
            )
        )

    fun returnOkResponse(
        success: Boolean = false,
        message: String
    ) = ResponseEntity
        .ok()
        .body(
            BaseResponse(
                success = success,
                message = message
            )
        )
}
