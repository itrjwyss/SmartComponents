package com.gioconda.electricity.config

import com.gioconda.electricity.contract.response.BaseResponse
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleValidationExceptions(ex: MethodArgumentNotValidException): ResponseEntity<BaseResponse> {
        val errors = ex.bindingResult.fieldErrors.joinToString("\n") {
            it.defaultMessage ?: "Error de validación"
        }

        return ResponseEntity
            .ok()
            .body(BaseResponse(message = errors))
    }
}
