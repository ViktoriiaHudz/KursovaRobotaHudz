package ua.opnu.labwork2.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import ua.opnu.labwork2.entity.TaskPriority;
import ua.opnu.labwork2.entity.TaskStatus;

@Schema(description = "Модель завдання")
public class TaskDTO {

    @Schema(description = "Ідентифікатор завдання",
            example = "1")
    public Long id;

    @Schema(description = "Назва завдання",
            example = "Реалізувати REST API")
    public String title;

    @Schema(description = "Опис завдання",
            example = "Створити REST-контролери")
    public String description;

    @Schema(description = "Статус завдання",
            example = "IN_PROGRESS")
    public TaskStatus status;

    @Schema(description = "Пріоритет завдання",
            example = "HIGH")
    public TaskPriority priority;

    @Schema(description = "ID проєкту",
            example = "3")
    public Long projectId;
}