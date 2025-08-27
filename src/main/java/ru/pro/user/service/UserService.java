package ru.pro.user.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.pro.user.dao.UserDao;
import ru.pro.user.model.User;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserDao userDao;

    @Autowired
    public UserService(UserDao userDao) {
        this.userDao = userDao;
    }

    public Optional<Long> createUser(String username) {
        return userDao.createUser(username);
    }

    public Optional<User> getUserById(Long id) {
        return userDao.getUserById(id);
    }

    public List<User> getAllUsers() {
        return userDao.getAllUsers();
    }

    public void updateUser(Long id, String username) {
        userDao.updateUser(id, username);
    }

    public void deleteUser(Long id) {
        userDao.deleteUser(id);
    }
}

