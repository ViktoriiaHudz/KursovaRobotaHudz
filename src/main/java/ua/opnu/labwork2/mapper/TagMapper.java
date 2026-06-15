package ua.opnu.labwork2.mapper;

import ua.opnu.labwork2.dto.TagDTO;
import ua.opnu.labwork2.entity.Tag;

public class TagMapper {

    public static TagDTO toDTO(Tag tag) {
        TagDTO dto = new TagDTO();

        dto.id = tag.getId();
        dto.name = tag.getName();
        dto.description = tag.getDescription();

        return dto;
    }

    public static Tag toEntity(TagDTO dto) {
        return null;
    }
}
