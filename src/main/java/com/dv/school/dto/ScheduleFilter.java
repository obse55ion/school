package com.dv.school.dto;

import java.time.LocalDateTime;

public record ScheduleFilter(
        Long groupId,
        Long teacherId,
        Long courseId,
        LocalDateTime dateFrom,
        LocalDateTime dateTo
) {
    public boolean isEmpty() {
        return groupId == null && teacherId == null && courseId == null
                && dateFrom == null && dateTo == null;
    }
}
