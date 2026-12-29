package com.dv.school.controller;

import com.dv.school.dto.teacher.TeacherCreateDto;
import com.dv.school.dto.teacher.TeacherDto;
import com.dv.school.service.TeacherService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/teacher")
public class TeacherController {

    private final TeacherService teacherService;

    @GetMapping
    public Page<TeacherDto> getAllTeacher(Pageable pageable){
        return teacherService.getAllTeachers(pageable);
    }

    @GetMapping("/{id}")
    public TeacherDto getTeacherById(@PathVariable Long id){
        return teacherService.getTeacherById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TeacherDto createTeacher(@RequestBody @Valid TeacherCreateDto teacherCreateDto){
        return teacherService.createTeacher(teacherCreateDto);
    }

    @PutMapping("/{id}")
    public TeacherDto updateTeacher(@PathVariable Long id, @RequestBody @Valid TeacherCreateDto teacherCreateDto){
        return teacherService.updateTeacher(id, teacherCreateDto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTeacher(@PathVariable Long id){
        teacherService.deleteTeacher(id);
    }
}
