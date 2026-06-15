package ua.opnu.labwork2.mapper;

import ua.opnu.labwork2.dto.ProjectDTO;
import ua.opnu.labwork2.entity.Project;

public class ProjectMapper {

    public static ProjectDTO toDTO(Project project) {

        ProjectDTO dto = new ProjectDTO();

        dto.setId(project.getId());
        dto.setName(project.getName());
        dto.setDescription(project.getDescription());
        dto.setCreatedDate(project.getCreatedDate());

        return dto;
    }

    public static Project toEntity(ProjectDTO dto) {

        Project project = new Project();

        project.setId(dto.getId());
        project.setName(dto.getName());
        project.setDescription(dto.getDescription());
        project.setCreatedDate(dto.getCreatedDate());

        return project;
    }
}