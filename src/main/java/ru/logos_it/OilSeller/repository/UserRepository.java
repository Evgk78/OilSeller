package ru.logos_it.OilSeller.repository;

import ru.logos_it.OilSeller.domain.user.Role;
import ru.logos_it.OilSeller.domain.user.User;

import java.util.Optional;

public interface UserRepository {

    Optional<User> findById(Long id);

    Optional<User> findByUsername(String username);

    void update (User user);

    void create (User user);

    void insertUserRole(User user, Role role);

    boolean isDocumentOuner(Long userId, Long documentId);

    void delete(Long id);

}
