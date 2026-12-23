package com.dv.school.dto;

import com.dv.school.entity.Course;
import com.dv.school.entity.Group;
import com.dv.school.entity.Teacher;

import java.time.LocalDateTime;

public record ScheduleDto(
        Group group,
        Teacher teacher,
        Course course,
        LocalDateTime startDate,
        LocalDateTime endDate
) {
}
