package com.dv.school.dto.student;

import java.util.Set;

public record StudentCreateDto(
        String name,
        String surname,
        Set<Long> groupId
) {
}
