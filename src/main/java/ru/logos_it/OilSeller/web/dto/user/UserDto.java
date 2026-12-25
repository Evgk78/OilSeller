package ru.logos_it.OilSeller.web.dto.user;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.hibernate.validator.constraints.Length;
import ru.logos_it.OilSeller.domain.document.Document;
import ru.logos_it.OilSeller.domain.user.Role;
import ru.logos_it.OilSeller.web.dto.validation.OnCreate;
import ru.logos_it.OilSeller.web.dto.validation.OnUpdate;

import java.util.List;
import java.util.Set;

@Data
public class UserDto {

    @NotNull(message = "Id must be not null!", groups = OnUpdate.class)
    private Long id;

    @NotNull(message = "Name must be not null!", groups = {OnUpdate.class, OnCreate.class})
    @Length(max = 50, message = "Name length must be smaller than 50 symbol.")
    private String name;

    @NotNull(message = "Username must be not null!", groups = {OnUpdate.class, OnCreate.class})
    @Length(max = 50, message = "Username length must be smaller than 50 symbol.")
    private String username;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @NotNull(message = "Password must be not null!", groups = {OnUpdate.class, OnCreate.class})
    private String password;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @NotNull(message = "Password confirmation must be not null!", groups = {OnCreate.class})
    private String passwordConfirm;

}
