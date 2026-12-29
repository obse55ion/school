package com.dv.school.mapper;

import com.dv.school.dto.teacher.TeacherCreateDto;
import com.dv.school.dto.teacher.TeacherDto;
import com.dv.school.entity.Teacher;
import org.mapstruct.InheritConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface TeacherMapper {

    TeacherDto toDto(Teacher entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "courses", ignore = true)
    Teacher toEntity(TeacherCreateDto dto);

    @InheritConfiguration(name = "toEntity")
    void update(TeacherCreateDto dto, @MappingTarget Teacher entity);
}
