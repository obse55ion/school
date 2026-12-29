package com.dv.school.mapper;

import com.dv.school.dto.course.CourseCreateDto;
import com.dv.school.dto.course.CourseDto;
import com.dv.school.entity.Course;
import com.dv.school.entity.Teacher;
import org.mapstruct.InheritConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface CourseMapper {

    CourseDto toDto(Course entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "groups", ignore = true)
    @Mapping(target = "teacher", source = "teacher")
    @Mapping(target = "name", source = "dto.name")
    Course toEntity(CourseCreateDto dto, Teacher teacher);

    @InheritConfiguration(name = "toEntity")
    void update(CourseCreateDto dto, Teacher teacher, @MappingTarget Course entity);
}
