package com.dv.school.dto.schedule;

import java.time.LocalDateTime;

public record ScheduleCreateDto(
        Long groupId,
        Long courseId,
        LocalDateTime startDate,
        LocalDateTime endDate
) {
}
