package ru.developer.spring.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegistrationForm(
        @NotBlank(message = "Введите имя пользователя")
        @Size(min = 3, max = 32, message = "Имя пользователя должно содержать от 3 до 32 символов")
        String username,

        @NotBlank(message = "Введите адрес электронной почты")
        @Email(message = "Некорректный адрес электронной почты")
        String email,

        @NotBlank(message = "Придумайте пароль")
        @Size(min = 8, message = "Пароль должен содержать как минимум 8 символов")
        String password

) {
    public RegistrationForm() {
        this("", "", "");
    }
}

