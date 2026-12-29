package com.dv.school.dto.student;

import com.dv.school.dto.group.GroupSummaryDto;

import java.util.Set;

public record StudentDto(
        Long id,
        String name,
        String surname,
        Set<GroupSummaryDto> groups
) {
}
