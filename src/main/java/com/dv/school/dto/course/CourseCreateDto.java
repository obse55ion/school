package com.dv.school.dto.course;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CourseCreateDto(
        @NotBlank(message = "Поле «Название» обязательно")
        @Size(max = 255, message = "Допускается не более 255 символов")
        String name,
        @Size(max = 255, message = "Допускается не более 255 символов")
        String description,
        @NotNull(message = "Укажите преподавателя")
        Long teacherId
) {
}
