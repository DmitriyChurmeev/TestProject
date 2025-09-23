package ru.pro.user.model.mapper;

import org.springframework.stereotype.Service;
import ru.pro.user.entity.UserEntity;
import ru.pro.user.model.User;

@Service
public class UserMapper {

    public User mapEntity(UserEntity entity) {
        return new User(entity.getId(), entity.getUsername());
    }

    public UserEntity mapModel(User model) {
        return new UserEntity(model.getId(), model.getUsername());
    }
}
