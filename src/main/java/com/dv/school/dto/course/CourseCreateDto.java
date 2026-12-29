package com.dv.school.dto.course;

public record CourseCreateDto(
        String name,
        String description,
        Long teacherId
) {
}
