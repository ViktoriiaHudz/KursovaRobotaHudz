package ua.opnu.labwork2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ua.opnu.labwork2.entity.Project;

public interface ProjectRepository extends JpaRepository<Project, Long> {
}