package ru.pro.rest.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * @author Churmeev Dmitriy
 */
public class UserDto {

    @JsonCreator
    public UserDto(@JsonProperty("id") Long id,
                   @JsonProperty("username") String username) {
        this.id = id;
        this.username = username;
    }

    @JsonProperty("id")
    private Long id;

    @JsonProperty("username")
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
