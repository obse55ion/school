package com.dv.school.dto.student;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.Set;

public record StudentCreateDto(
        @NotBlank(message = "Поле «Имя» обязательно")
        @Size(max = 255, message = "Допускается не более 255 символов")
        String name,
        @NotBlank(message = "Поле «Фамилия» обязательно")
        @Size(max = 255, message = "Допускается не более 255 символов")
        String surname,
        @NotEmpty(message = "Студент должен состоять минимум в одной группе")
        Set<@NotNull(message = "Укажите идентификатор") Long> groupId
) {
}
