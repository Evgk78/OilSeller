package ru.logos_it.OilSeller.domain.user;

import lombok.Data;
import ru.logos_it.OilSeller.domain.document.Document;

import java.util.List;
import java.util.Set;

@Data
public class User {
    private Long id;
    private String name;
    private String username;
    private String email;
    private String password;
    private String passwordConfirm;
    private Set<Role> roles;
    private List<Document> documents;
}
