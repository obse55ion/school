package com.dv.school.dto.group;

import java.util.Set;

public record GroupCreateDto(
        String name,
        Set<Long> courseIds
) {
}
