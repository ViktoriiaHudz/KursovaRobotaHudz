package ua.opnu.labwork2.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ua.opnu.labwork2.dto.ProjectDTO;
import ua.opnu.labwork2.mapper.ProjectMapper;
import ua.opnu.labwork2.service.ProjectService;

import java.util.List;

@RestController
@RequestMapping("/projects")
@RequiredArgsConstructor
@Tag(
        name = "Проєкти",
        description = "Операції для управління проєктами"
)
public class ProjectController {

    private final ProjectService projectService;

    @Operation(
            summary = "Отримати всі проєкти",
            description = "Повертає список усіх проєктів системи"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Список проєктів успішно отримано"
            )
    })
    @GetMapping
    public List<ProjectDTO> getAll() {
        return projectService.getAll()
                .stream()
                .map(ProjectMapper::toDTO)
                .toList();
    }

    @Operation(
            summary = "Отримати проєкт за ID",
            description = "Повертає інформацію про проєкт за його ідентифікатором"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Проєкт знайдено"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Проєкт не знайдено"
            )
    })
    @GetMapping("/{id}")
    public ProjectDTO getById(@PathVariable Long id) {
        return ProjectMapper.toDTO(projectService.getById(id));
    }

    @Operation(
            summary = "Створити проєкт",
            description = "Створює новий проєкт у системі"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Проєкт створено"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Некоректні вхідні дані"
            )
    })
    @PostMapping
    public ProjectDTO create(@RequestBody ProjectDTO dto) {
        return ProjectMapper.toDTO(
                projectService.create(ProjectMapper.toEntity(dto))
        );
    }

    @Operation(
            summary = "Видалити проєкт",
            description = "Видаляє проєкт за його ідентифікатором"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "Проєкт успішно видалено"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Проєкт не знайдено"
            )
    })
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        projectService.delete(id);
    }
}