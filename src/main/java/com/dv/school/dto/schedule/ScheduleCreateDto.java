package com.dv.school.dto.schedule;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record ScheduleCreateDto(
        @NotNull(message = "Укажите группу")
        Long groupId,
        @NotNull(message = "Укажите курс")
        Long courseId,
        @NotNull(message = "Укажите начало занятия")
        LocalDateTime startDate,
        @NotNull(message = "Укажите окончание занятия")
        LocalDateTime endDate
) {
}
