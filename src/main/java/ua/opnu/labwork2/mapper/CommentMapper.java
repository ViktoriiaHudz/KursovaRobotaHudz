package ua.opnu.labwork2.mapper;

import ua.opnu.labwork2.dto.CommentDTO;
import ua.opnu.labwork2.entity.Comment;

public class CommentMapper {

    public static CommentDTO toDTO(Comment comment) {
        CommentDTO dto = new CommentDTO();

        dto.id = comment.getId();
        dto.text = comment.getText();
        dto.createdDate = comment.getCreatedDate();

        if (comment.getTask() != null) {
            dto.taskId = comment.getTask().getId();
        }

        if (comment.getAuthor() != null) {
            dto.userId = comment.getAuthor().getId();
        }

        return dto;
    }

    public static Comment toEntity(CommentDTO dto) {
        return null;
    }
}