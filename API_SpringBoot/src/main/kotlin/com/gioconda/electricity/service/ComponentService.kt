package com.gioconda.electricity.service

import com.gioconda.electricity.contract.result.BaseResult
import com.gioconda.electricity.contract.result.ComponentResult
import com.gioconda.electricity.contract.result.ListComponentResult
import com.gioconda.electricity.model.ComponentEntity
import com.gioconda.electricity.repository.ComponentRepository
import com.gioconda.electricity.repository.UserRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class ComponentService(
    private val componentRepository: ComponentRepository,
    private val userRepository: UserRepository
) {

    fun getActiveComponents(userId: Long): ListComponentResult {
        val components = componentRepository.findAllByUserIdAndStatusTrue(userId)

        return ListComponentResult(
            success = true,
            message = "",
            components = components.map { it.code }
        )
    }

    @Transactional
    fun addComponent(userId: Long, code: String): ComponentResult {
        var existingComponent = componentRepository.findByCodeAndUserId(code, userId)

        return if (existingComponent != null) {
            if (existingComponent.status) {
                ComponentResult(message = "El componente con código '$code' ya está registrado y activo.")
            } else {
                existingComponent.status = true
                existingComponent = componentRepository.save(existingComponent)
                ComponentResult(
                    success = true,
                    message = "El componente ha sido reactivado exitosamente.",
                    component = existingComponent
                )
            }
        } else {
            val user = userRepository.findById(userId).orElse(null)
                ?: return ComponentResult(message = "Ha ocurrido un error al agregar el componente.")

            var component = ComponentEntity(
                code = code,
                user = user
            )

            component = componentRepository.save(component)

            ComponentResult(
                success = true,
                message = "El componente ha sido agregado exitosamente.",
                component = component
            )
        }
    }

    @Transactional
    fun removeComponent(userId: Long, code: String): BaseResult {
        val component = componentRepository.findByCodeAndUserId(code, userId)

        return if (component == null || !component.status) {
            BaseResult(message = "El componente con código '$code' no fue encontrado o ya está inactivo.")
        } else {
            component.status = false
            componentRepository.save(component)
            BaseResult(
                success = true,
                message = "El componente ha sido removido exitosamente."
            )
        }
    }
}
