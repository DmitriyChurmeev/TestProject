package ru.pro;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import ru.pro.user.model.User;
import ru.pro.user.service.UserService;

@Component
public class AppRunner implements CommandLineRunner {

    @Autowired
    private final UserService userService;

    public AppRunner(UserService userService) {
        this.userService = userService;
    }

    @Override
    public void run(String... args) {

        User user1 = userService.createUser("Roman");
        User user2 = userService.createUser("Jon");

        System.out.println(userService.getAllUsers());

        userService.updateUser(user1.getId(), "Mihail");
        userService.deleteUser(user2.getId());

        System.out.println(userService.getAllUsers());
        userService.deleteUser(user1.getId());
    }
}
