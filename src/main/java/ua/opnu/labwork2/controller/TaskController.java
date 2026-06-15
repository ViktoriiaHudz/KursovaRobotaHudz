package ua.opnu.labwork2.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ua.opnu.labwork2.dto.TaskDTO;
import ua.opnu.labwork2.mapper.TaskMapper;
import ua.opnu.labwork2.service.TaskService;

import java.util.List;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;


    @GetMapping
    public List<TaskDTO> getAll() {
        return taskService.getAll()
                .stream()
                .map(TaskMapper::toDTO)
                .toList();
    }

    @GetMapping("/{id}")
    public TaskDTO getById(@PathVariable Long id) {
        return TaskMapper.toDTO(taskService.getById(id));
    }

    @PostMapping
    public TaskDTO create(@RequestBody TaskDTO dto) {
        return TaskMapper.toDTO(taskService.create(
                TaskMapper.toEntity(dto)
        ));
    }

    @GetMapping("/project/{projectId}")
    public List<TaskDTO> getByProject(@PathVariable Long projectId) {
        return taskService.getByProject(projectId)
                .stream()
                .map(TaskMapper::toDTO)
                .toList();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        taskService.delete(id);
    }
}
