package ru.pro.user.rest.dto.mapper;

import org.springframework.stereotype.Service;
import ru.pro.user.model.User;
import ru.pro.user.rest.dto.UserDto;

@Service
public class UserDtoMapper {

    public UserDto mapDto(User model) {
        return new UserDto(model.getId(), model.getUsername());
    }
}
