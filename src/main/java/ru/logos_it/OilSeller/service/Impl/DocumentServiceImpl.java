package ru.logos_it.OilSeller.service.Impl;

import org.springframework.stereotype.Service;
import ru.logos_it.OilSeller.domain.document.Document;
import ru.logos_it.OilSeller.service.DocumentService;

import java.util.List;

@Service
public class DocumentServiceImpl implements DocumentService {
    @Override
    public Document getById(Long id) {
        return null;
    }

    @Override
    public List<Document> getAllbyUserId(Long userId) {
        return List.of();
    }

    @Override
    public Document create(Document document, long id) {
        return null;
    }

    @Override
    public Document update(Document document) {
        return null;
    }

    @Override
    public void delete(Long id) {

    }
}
