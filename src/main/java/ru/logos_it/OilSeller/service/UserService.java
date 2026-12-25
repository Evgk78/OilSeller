package ru.logos_it.OilSeller.service;

import ru.logos_it.OilSeller.domain.user.User;

public interface UserService {

    User getById(Long id);

    User getByUsername(String username);

    User create(User user);

    User update(User user);

    boolean isDocumentOwner(Long userId, Long documentId);

    void delete(Long id);

}
