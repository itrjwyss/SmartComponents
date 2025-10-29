package com.gioconda.electricity.config

import com.fasterxml.jackson.databind.ObjectMapper
import org.springframework.stereotype.Component

@Component
class JsonParser(private val objectMapper: ObjectMapper) {

    fun parseObjectToStr(any: Any): String {
        return objectMapper.writeValueAsString(any)
    }

    fun <T> parseStrToObject(strJson: String, typeClass: Class<T>): T? {
        return try {
            objectMapper.readValue(strJson, typeClass)
        } catch (e: Exception) {
            null
        }
    }
}
