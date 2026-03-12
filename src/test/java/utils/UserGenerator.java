package utils;

import model.CreateUser;

import java.util.UUID;

public class UserGenerator {

    public static CreateUser randomUser(){
        return new CreateUser("user" + UUID.randomUUID() + "@mail.ru", "Password123", "Ivan");
    }
}
