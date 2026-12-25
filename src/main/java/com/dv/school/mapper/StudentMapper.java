package com.dv.school.mapper;

import com.dv.school.dto.student.StudentCreateDto;
import com.dv.school.dto.student.StudentDto;
import com.dv.school.entity.Group;
import com.dv.school.entity.Student;
import org.mapstruct.InheritConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import java.util.Set;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface StudentMapper {

    StudentDto toDto(Student entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "groups", source = "groups")
    Student toEntity(StudentCreateDto dto, Set<Group> groups);

    @InheritConfiguration(name = "toEntity")
    void update(StudentCreateDto dto, Set<Group> groups, @MappingTarget Student entity);
}
