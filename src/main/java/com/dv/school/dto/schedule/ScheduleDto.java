package com.dv.school.dto.schedule;

import com.dv.school.dto.course.CourseSummaryDto;
import com.dv.school.dto.group.GroupSummaryDto;
import com.dv.school.dto.teacher.TeacherDto;

import java.time.LocalDateTime;

public record ScheduleDto(
        Long id,
        GroupSummaryDto group,
        TeacherDto teacher,
        CourseSummaryDto course,
        LocalDateTime startDate,
        LocalDateTime endDate
) {
}
