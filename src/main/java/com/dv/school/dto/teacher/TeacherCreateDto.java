package com.dv.school.dto.teacher;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TeacherCreateDto(
        @NotBlank(message = "Поле «Имя» обязательно")
        @Size(max = 255, message = "Допускается не более 255 символов")
        String name,
        @NotBlank(message = "Поле «Фамилия» обязательно")
        @Size(max = 255, message = "Допускается не более 255 символов")
        String surname
) {
}
