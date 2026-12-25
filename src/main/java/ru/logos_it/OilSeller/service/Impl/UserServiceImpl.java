package ru.logos_it.OilSeller.service.Impl;

import org.springframework.stereotype.Service;
import ru.logos_it.OilSeller.domain.user.User;
import ru.logos_it.OilSeller.service.UserService;

@Service
public class UserServiceImpl implements UserService {

    @Override
    public User getById(Long id) {
        return null;
    }

    @Override
    public User getByUsername(String username) {
        return null;
    }

    @Override
    public User create(User user) {
        return null;
    }

    @Override
    public User update(User user) {
        return null;
    }

    @Override
    public boolean isDocumentOwner(Long userId, Long documentId) {
        return false;
    }

    @Override
    public void delete(Long id) {

    }
}
