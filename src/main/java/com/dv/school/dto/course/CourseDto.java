package com.dv.school.dto.course;

import com.dv.school.dto.teacher.TeacherDto;


public record CourseDto(
        Long id,
        String name,
        String description,
        TeacherDto teacher
) {
}
