package ru.logos_it.OilSeller.web.mappers;

import org.mapstruct.Mapper;
import ru.logos_it.OilSeller.domain.user.User;
import ru.logos_it.OilSeller.web.dto.user.UserDto;

@Mapper(componentModel = "spring")
public interface UserMapper {

   UserDto toDto(User user);

   User toEntity(UserDto dto);
}
