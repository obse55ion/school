package com.dv.school.dto.group;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.Set;

public record GroupCreateDto(
        @NotBlank(message = "Поле «Название» обязательно")
        @Size(max = 255, message = "Допускается не более 255 символов")
        String name,
        Set<@NotNull(message = "Укажите идентификатор") Long> courseIds
) {
}
