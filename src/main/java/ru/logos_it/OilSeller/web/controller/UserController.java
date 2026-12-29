package ru.logos_it.OilSeller.web.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import ru.logos_it.OilSeller.domain.document.Document;
import ru.logos_it.OilSeller.domain.user.User;
import ru.logos_it.OilSeller.service.DocumentService;
import ru.logos_it.OilSeller.service.UserService;
import ru.logos_it.OilSeller.web.dto.document.DocumentDto;
import ru.logos_it.OilSeller.web.dto.user.UserDto;
import ru.logos_it.OilSeller.web.dto.validation.OnCreate;
import ru.logos_it.OilSeller.web.dto.validation.OnUpdate;
import ru.logos_it.OilSeller.web.mappers.DocumentMapper;
import ru.logos_it.OilSeller.web.mappers.UserMapper;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
@Validated
public class UserController {
    private final UserService userService;
    private final DocumentService documentService;

    private final UserMapper userMapper;
    private final DocumentMapper documentMapper;

    @PutMapping
    public UserDto update(@Validated(OnUpdate.class) @RequestBody UserDto dto) {
        User user = userMapper.toEntity(dto);
        User updatedUser = userService.update(user);
        return userMapper.toDto(updatedUser);
    }
    @GetMapping("/{id}")
    public UserDto getById(@PathVariable Long id) {
        User user = userService.getById(id);
        return userMapper.toDto(user);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        userService.delete(id);
    }

    @GetMapping("/{id}/documents")
    public List<DocumentDto> getDocuments(@PathVariable Long id) {
        List<Document> documents = documentService.getAllbyUserId(id);
        return documentMapper.toDto(documents);
    }

    @PostMapping("/{id}/documents")
    public DocumentDto createDocument(@PathVariable Long id, @Validated(OnCreate.class) @RequestBody DocumentDto dto) {
        Document document = documentMapper.toEntity(dto);
        Document createdDocument = documentService.create(document, id);
        return documentMapper.toDto(createdDocument);
    }
}
