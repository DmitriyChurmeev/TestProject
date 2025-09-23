package ru.pro.user.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.pro.user.entity.UserEntity;
import ru.pro.user.model.mapper.UserMapper;
import ru.pro.user.model.User;
import ru.pro.user.repository.UserRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Autowired
    public UserService(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    public User createUser(String username) {
         UserEntity newUSer = userRepository.save(new UserEntity(null, username));
         return userMapper.mapEntity(newUSer);
    }

    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id)
                .map(userMapper::mapEntity);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll().stream()
                .map(userMapper::mapEntity)
                .collect(Collectors.toList());
    }

    public void updateUser(Long id, String username) {
        userRepository.updateUser(id, username);
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}

