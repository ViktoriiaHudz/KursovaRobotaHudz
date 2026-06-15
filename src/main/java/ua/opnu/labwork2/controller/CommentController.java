package ua.opnu.labwork2.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ua.opnu.labwork2.dto.CommentDTO;
import ua.opnu.labwork2.mapper.CommentMapper;
import ua.opnu.labwork2.service.CommentService;

import java.util.List;

@RestController
@RequestMapping("/comments")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;


    @GetMapping
    public List<CommentDTO> getAll() {
        return commentService.getAll()
                .stream()
                .map(CommentMapper::toDTO)
                .toList();
    }

    @PostMapping
    public CommentDTO create(@RequestBody CommentDTO dto) {
        return CommentMapper.toDTO(
                commentService.create(CommentMapper.toEntity(dto))
        );
    }

    @GetMapping("/task/{taskId}")
    public List<CommentDTO> getByTask(@PathVariable Long taskId) {
        return commentService.getByTask(taskId)
                .stream()
                .map(CommentMapper::toDTO)
                .toList();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        commentService.delete(id);
    }
}