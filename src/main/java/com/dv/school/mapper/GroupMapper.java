package com.dv.school.mapper;

import com.dv.school.dto.group.GroupCreateDto;
import com.dv.school.dto.group.GroupDto;
import com.dv.school.entity.Course;
import com.dv.school.entity.Group;
import org.mapstruct.InheritConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import java.util.Set;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface GroupMapper {

    GroupDto toDto(Group entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "students", ignore = true)
    @Mapping(target = "courses", source = "courses")
    Group toEntity(GroupCreateDto dto, Set<Course> courses);

    @InheritConfiguration(name = "toEntity")
    void update(GroupCreateDto dto, Set<Course> courses, @MappingTarget Group entity);
}
