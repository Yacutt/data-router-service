package ru.bmstu.datarouter.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.util.List;

@Data
public class DbRegistrationRequest {

    @NotEmpty(message = "Список баз данных не может быть пустым")
    private List<@Valid DbConfig> databases;

    @Data
    public static class DbConfig {
        @NotNull(message = "Имя базы данных обязательно")
        private String name;

        @NotNull(message = "URI базы данных обязателен")
        private String uri;

        @NotNull(message = "Пользователь обязателен")
        private String user;

        @NotNull(message = "Пароль обязателен")
        private String password;
    }
}