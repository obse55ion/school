package com.dv.school.mapper;

import com.dv.school.dto.student.StudentDto;
import com.dv.school.entity.Student;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.stereotype.Component;

@Mapper(componentModel = "spring")
public interface StudentMapper {

    StudentDto toDto(Student student);

    @Mapping(target = "id", ignore = true)
    Student toEntity(StudentDto studentDto);
}
