package org.example;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.model.User;
import org.example.service.UserService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.IOException;

@Slf4j
@SpringBootApplication
@RequiredArgsConstructor
public class Main {

    public static void main(String[] args) throws IOException {
        var ctx = SpringApplication.run(Main.class, args);

        var tableCreator = ctx.getBean(UserTableCreator.class);
        tableCreator.createTable();

        final var userService = ctx.getBean(UserService.class);

        log.info("Начало выполнения CRUD операций");
        User user1 = userService.createUser("Василий");
        User user2 = userService.createUser("Анна");

        log.info("Первый пользователь: {}", userService.getUserById(user1.getId()));
        log.info("Второй пользователь: {}", userService.getUserById(user2.getId()));
        log.info("Результат попытки изменения первого пользователя = {}.", userService.updateUser(user1.getId(), "Пётр"));
        log.info("Результат изменения первого пользователя = {}.", userService.getUserById(user1.getId()));
        log.info("Текущие пользователи в нашей таблице: {}", userService.getAllUsers());
        log.info("Результат попытки удаления первого пользователя: {}", userService.deleteUser(user1.getId()));
        log.info("Результат попытки удаления второго пользователя: {}", userService.deleteUser(user2.getId()));
        log.info("Текущие пользователи в нашей таблице: {}", userService.getAllUsers());

        try {
            log.info("Попытка получения второго пользователя");
            userService.getUserById(user2.getId());
        } catch (Exception e) {
            log.error("Ошибка поиска второго пользователя.", e);
        }
    }

}