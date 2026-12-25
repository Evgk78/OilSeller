package ru.logos_it.OilSeller.web.mappers;

import org.mapstruct.Mapper;
import ru.logos_it.OilSeller.domain.document.Document;
import ru.logos_it.OilSeller.web.dto.document.DocumentDto;

import java.util.List;

@Mapper(componentModel = "spring")
public interface DocumentMapper {

    DocumentDto toDto(Document document);

    List<DocumentDto> toDto(List<Document> documents);

    Document toEntity(DocumentDto dto);
}
