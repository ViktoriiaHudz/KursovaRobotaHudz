package ua.opnu.labwork2.mapper;

import ua.opnu.labwork2.dto.TaskDTO;
import ua.opnu.labwork2.entity.Task;

public class TaskMapper {

    public static TaskDTO toDTO(Task task) {
        TaskDTO dto = new TaskDTO();

        dto.id = task.getId();
        dto.title = task.getTitle();
        dto.description = task.getDescription();
        dto.status = task.getStatus();
        dto.priority = task.getPriority();

        if (task.getProject() != null) {
            dto.projectId = task.getProject().getId();
        }

        return dto;
    }

    public static Task toEntity(TaskDTO dto) {
        return null;
    }
}