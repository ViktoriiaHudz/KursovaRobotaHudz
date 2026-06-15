package ua.opnu.labwork2.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ua.opnu.labwork2.dto.UserDTO;
import ua.opnu.labwork2.mapper.UserMapper;
import ua.opnu.labwork2.service.UserService;

import java.util.List;
@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
@Tag(
        name = "Користувачі",
        description = "Операції для управління користувачами системи"
)
public class UserController {

    private final UserService userService;

    @Operation(
            summary = "Отримати всіх користувачів",
            description = "Повертає список усіх зареєстрованих користувачів системи"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200",
                    description = "Список користувачів успішно отримано")
    })
    @GetMapping
    public List<UserDTO> getAll() {
        return userService.getAll()
                .stream()
                .map(UserMapper::toDTO)
                .toList();
    }

    @Operation(
            summary = "Отримати користувача за ID",
            description = "Повертає інформацію про користувача за його ідентифікатором"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200",
                    description = "Користувача знайдено"),
            @ApiResponse(responseCode = "404",
                    description = "Користувача не знайдено")
    })
    @GetMapping("/{id}")
    public UserDTO getById(@PathVariable Long id) {
        return UserMapper.toDTO(userService.getById(id));
    }

    @Operation(
            summary = "Створити користувача",
            description = "Створює нового користувача у системі"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201",
                    description = "Користувача створено"),
            @ApiResponse(responseCode = "400",
                    description = "Некоректні вхідні дані")
    })
    @PostMapping
    public UserDTO create(@RequestBody UserDTO dto) {
        return UserMapper.toDTO(userService.create(
                UserMapper.toEntity(dto)
        ));
    }

    @Operation(
            summary = "Видалити користувача",
            description = "Видаляє користувача за його ідентифікатором"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204",
                    description = "Користувача видалено"),
            @ApiResponse(responseCode = "404",
                    description = "Користувача не знайдено")
    })
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        userService.delete(id);
    }
}