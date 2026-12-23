package com.dv.school.dto.student;

import com.dv.school.dto.group.GroupDto;
import com.dv.school.entity.Group;

import java.util.Set;

public record StudentDto(
        String name,
        String surname,
        Set<GroupDto> groups) {
}
