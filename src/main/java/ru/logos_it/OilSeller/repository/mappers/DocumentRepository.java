package ru.logos_it.OilSeller.repository.mappers;

import ru.logos_it.OilSeller.domain.document.Document;

import java.util.List;
import java.util.Optional;

public interface DocumentRepository {

    Optional<Document> findById(Long id);

    List<Document> findAllByUserId(Long userId);

    void assignToDocument(Long userId, Long documentId);

    void updateDocument(Document document);

    void createDocument(Document document);

    void deleteDocument(Long id);
}
