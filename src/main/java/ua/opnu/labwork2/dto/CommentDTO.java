package ua.opnu.labwork2.dto;

import java.time.LocalDateTime;

public class CommentDTO {

    public Long id;
    public String text;
    public LocalDateTime createdDate;

    public Long taskId;
    public Long userId;
}