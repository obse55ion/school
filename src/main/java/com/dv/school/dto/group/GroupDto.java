package com.dv.school.dto.group;

import com.dv.school.dto.course.CourseSummaryDto;

import java.util.Set;

public record GroupDto(
        Long id,
        String name,
        Set<CourseSummaryDto> courses
) {
}
