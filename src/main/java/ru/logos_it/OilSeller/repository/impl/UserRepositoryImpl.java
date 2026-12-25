package ru.logos_it.OilSeller.repository.impl;

import org.springframework.stereotype.Repository;
import ru.logos_it.OilSeller.domain.user.Role;
import ru.logos_it.OilSeller.domain.user.User;
import ru.logos_it.OilSeller.repository.UserRepository;
import java.util.Optional;

@Repository
public class UserRepositoryImpl implements UserRepository {

    @Override
    public Optional<User> findById(Long id) {
        return Optional.empty();
    }

    @Override
    public Optional<User> findByUsername(String username) {
        return Optional.empty();
    }

    @Override
    public void update(User user) {

    }

    @Override
    public void create(User user) {

    }

    @Override
    public void insertUserRole(User user, Role role) {

    }

    @Override
    public boolean isDocumentOuner(Long userId, Long documentId) {
        return false;
    }

    @Override
    public void delete(Long id) {

    }
}
