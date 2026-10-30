package ru.developer.spring.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record LoginForm(
        @NotBlank(message = "Укажите имя пользователя")
        @Size(min = 3, max = 32, message = "Недопустимое имя пользователя")
        String username,

        @NotBlank(message = "Укажите пароль")
        String password
) {}
