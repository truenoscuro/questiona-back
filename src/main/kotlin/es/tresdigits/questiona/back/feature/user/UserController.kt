package es.tresdigits.questiona.back.feature.user

import es.tresdigits.questiona.back.common.BaseController
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

/**
 * Controlador para la gestión de usuarios.
 */
@RestController
@RequestMapping("/user")
class UserController(
    service: UserService
) : BaseController<UserDto, UserFilter>(service)
