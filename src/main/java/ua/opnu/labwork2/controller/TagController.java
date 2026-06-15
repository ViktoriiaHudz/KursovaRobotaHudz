package ua.opnu.labwork2.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ua.opnu.labwork2.dto.TagDTO;
import ua.opnu.labwork2.mapper.TagMapper;
import ua.opnu.labwork2.service.TagService;

import java.util.List;

@RestController
@RequestMapping("/tags")
@RequiredArgsConstructor
public class TagController {

    private final TagService tagService;


    @GetMapping
    public List<TagDTO> getAll() {
        return tagService.getAll()
                .stream()
                .map(TagMapper::toDTO)
                .toList();
    }

    @PostMapping
    public TagDTO create(@RequestBody TagDTO dto) {
        return TagMapper.toDTO(tagService.create(
                TagMapper.toEntity(dto)
        ));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        tagService.delete(id);
    }
}