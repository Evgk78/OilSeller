package ru.logos_it.OilSeller.repository.impl;

import org.springframework.stereotype.Repository;
import ru.logos_it.OilSeller.domain.document.Document;
import ru.logos_it.OilSeller.repository.mappers.DocumentRepository;
import java.util.List;
import java.util.Optional;

@Repository
public class DocumentRepositoryImpl implements DocumentRepository {

    @Override
    public Optional<Document> findById(Long id) {
        return Optional.empty();
    }

    @Override
    public List<Document> findAllByUserId(Long userId) {
        return List.of();
    }

    @Override
    public void assignToDocument(Long userId, Long documentId) {

    }

    @Override
    public void updateDocument(Document document) {

    }

    @Override
    public void createDocument(Document document) {

    }

    @Override
    public void deleteDocument(Long id) {

    }
}
