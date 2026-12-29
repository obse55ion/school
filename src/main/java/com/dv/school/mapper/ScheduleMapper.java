package com.dv.school.mapper;

import com.dv.school.dto.schedule.ScheduleCreateDto;
import com.dv.school.dto.schedule.ScheduleDto;
import com.dv.school.entity.Course;
import com.dv.school.entity.Group;
import com.dv.school.entity.Schedule;
import org.mapstruct.InheritConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface ScheduleMapper {

    @Mapping(target = "group", source = "studyGroup")
    ScheduleDto toDto(Schedule entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "studyGroup", source = "studyGroup")
    @Mapping(target = "course", source = "course")
    @Mapping(target = "teacher", source = "course.teacher")
    Schedule toEntity(ScheduleCreateDto dto, Group studyGroup, Course course);

    @InheritConfiguration(name = "toEntity")
    void update(ScheduleCreateDto dto, Group studyGroup, Course course, @MappingTarget Schedule entity);
}
