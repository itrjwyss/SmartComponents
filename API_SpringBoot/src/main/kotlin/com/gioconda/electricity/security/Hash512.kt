package com.gioconda.electricity.security

import org.springframework.stereotype.Component
import java.security.MessageDigest

@Component
class Hash512 {

    fun hash(data: String): String {
        val digest = MessageDigest.getInstance("SHA-512")
        val hashBytes = digest.digest(data.toByteArray(Charsets.UTF_8))
        return hashBytes.joinToString("") { "%02x".format(it) }
    }
}
