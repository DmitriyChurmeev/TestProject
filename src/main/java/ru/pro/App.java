package ru.pro;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import ru.pro.user.service.UserService;

@ComponentScan
public class App {

    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(App.class);
        UserService userService = context.getBean(UserService.class);


        Long userId1 = userService.createUser("Roman").orElseThrow();
        Long userId2 = userService.createUser("Jon").orElseThrow();

        System.out.println(userService.getAllUsers());

        userService.updateUser(userId1, "Mihail");
        userService.deleteUser(userId2);

        System.out.println(userService.getAllUsers());
        userService.deleteUser(userId1);

    }
}