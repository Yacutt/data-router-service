package ru.bmstu.datarouter.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class DataRequest {
    @NotNull(message = "Поле 'type' обязательно")
    private Integer type;

    @NotBlank(message = "Поле 'randomText' обязательно")
    private String randomText;
}