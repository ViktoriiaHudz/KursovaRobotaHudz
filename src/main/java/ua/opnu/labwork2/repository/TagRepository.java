package ua.opnu.labwork2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ua.opnu.labwork2.entity.Tag;

public interface TagRepository extends JpaRepository<Tag, Long> {
}