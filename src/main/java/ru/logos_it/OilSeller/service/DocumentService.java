package ru.logos_it.OilSeller.service;

import ru.logos_it.OilSeller.domain.document.Document;

import java.util.List;

public interface DocumentService {

    Document getById(Long id);

    List<Document> getAllbyUserId(Long userId);

    Document create(Document document, long id);

    Document update(Document document);

    void delete(Long id);

}
