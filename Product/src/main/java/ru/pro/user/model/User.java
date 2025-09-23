package ru.pro.user.model;

public class User {

    public User(Long id, String username) {
        this.id = id;
        this.username = username;
    }

    private Long id;
    private String username;

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", username='" + username + '\'' +
                '}';
    }
}
