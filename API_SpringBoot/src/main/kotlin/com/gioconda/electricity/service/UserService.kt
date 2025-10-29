package com.gioconda.electricity.service

import com.gioconda.electricity.contract.result.UserResult
import com.gioconda.electricity.model.PermissionEntity
import com.gioconda.electricity.model.UserEntity
import com.gioconda.electricity.repository.UserRepository
import com.gioconda.electricity.security.Hash512
import org.springframework.stereotype.Service

@Service
class UserService(
    private val userRepository: UserRepository,
    private val hash: Hash512
) {

    fun registerUser(
        email: String,
        password: String,
        name: String,
        componentsAccess: Boolean = false,
        usersAccess: Boolean = false,
    ): UserResult {
        val hashedEmail = hash.hash(email)
        val hashedPassword = hash.hash(password)

        if (userRepository.existsByEmail(hashedEmail)) {
            return UserResult(message = "El correo electrónico ya se encuentra registrado en el sistema.")
        }

        var user = UserEntity(
            email = hashedEmail,
            password = hashedPassword,
            name = name
        )

        val permission = PermissionEntity(
            componentsAccess = componentsAccess,
            usersAccess = usersAccess,
            user = user,
        )

        user.permission = permission
        user = userRepository.save(user)

        return UserResult(
            success = true,
            message = "Tu usuario ha sido creado con éxito.",
            user = user
        )
    }

    fun login(email: String, password: String): UserResult {
        val hashedEmail = hash.hash(email)
        val hashedPassword = hash.hash(password)

        val user = userRepository.findByEmailAndPassword(hashedEmail, hashedPassword)
            ?: return UserResult(message = "Credenciales inválida, por favor revisa.")

        return UserResult(
            success = true,
            message = "Inicio de sesión exitoso.",
            user = user
        )
    }
}
