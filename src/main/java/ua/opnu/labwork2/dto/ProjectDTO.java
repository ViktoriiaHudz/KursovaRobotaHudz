package ua.opnu.labwork2.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;

@Schema(description = "Інформація про проєкт")
public class ProjectDTO {

    @Schema(
            description = "Ідентифікатор проєкту",
            example = "1"
    )
    private Long id;

    @Schema(
            description = "Назва проєкту",
            example = "CRM система",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "Назва проєкту не може бути порожньою")
    private String name;

    @Schema(
            description = "Опис проєкту",
            example = "Система управління клієнтами"
    )
    private String description;

    @Schema(
            description = "Дата створення проєкту",
            example = "2026-06-15"
    )
    private LocalDate createdDate;

    public ProjectDTO() {
    }

    public ProjectDTO(Long id, String name, String description, LocalDate createdDate) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.createdDate = createdDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
    }
}