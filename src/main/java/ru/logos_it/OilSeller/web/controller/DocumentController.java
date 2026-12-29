package ru.logos_it.OilSeller.web.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import ru.logos_it.OilSeller.domain.document.Document;
import ru.logos_it.OilSeller.service.DocumentService;
import ru.logos_it.OilSeller.web.dto.document.DocumentDto;
import ru.logos_it.OilSeller.web.dto.validation.OnUpdate;
import ru.logos_it.OilSeller.web.mappers.DocumentMapper;

@RestController
@RequestMapping("/api/v1/documents")
@RequiredArgsConstructor
@Validated
public class DocumentController {
    private final DocumentService documentService;
    private final DocumentMapper documentMapper;

    @GetMapping("/{id}")
    public DocumentDto getDocumentById(@PathVariable long id) {
        Document document = documentService.getById(id);
        return documentMapper.toDto(document);
    }

    @DeleteMapping("/{id}")
    public void deleteDocumentById(@PathVariable long id) {
        documentService.delete(id);
    }

    @PutMapping
    public DocumentDto update(@Validated(OnUpdate.class) @RequestBody DocumentDto dto) {
        Document document = documentMapper.toEntity(dto);
        Document updatedDocument = documentService.update(document);
        return documentMapper.toDto(updatedDocument);
    }
}
