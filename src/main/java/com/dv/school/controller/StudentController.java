package com.dv.school.controller;

import com.dv.school.dto.student.StudentCreateDto;
import com.dv.school.dto.student.StudentDto;
import com.dv.school.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/student")
public class StudentController {

    private final StudentService studentService;

    @GetMapping
    public Page<StudentDto> getAllStudent(Pageable pageable){
        return studentService.getAllStudent(pageable);
    }

    @GetMapping("/group/{groupId}")
    public Page<StudentDto> getStudentsByGroupId(@PathVariable Long groupId, Pageable pageable){
        return studentService.getStudentsByGroupId(groupId, pageable);
    }

    @GetMapping("/{id}")
    public StudentDto getStudentById(@PathVariable Long id){
        return studentService.getStudentById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StudentDto createStudent(@RequestBody @Valid StudentCreateDto studentCreateDto){
        return studentService.create(studentCreateDto);
    }

    @PutMapping("/{id}")
    public StudentDto updateStudent(@PathVariable Long id, @RequestBody @Valid StudentCreateDto studentCreateDto){
        return studentService.updateStudent(id, studentCreateDto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteStudent(@PathVariable Long id){
        studentService.deleteStudent(id);
    }

    @PutMapping("/{studentId}/group/{groupId}")
    public StudentDto addStudentToGroup(@PathVariable Long studentId, @PathVariable Long groupId){
        return studentService.addStudentToGroup(studentId, groupId);
    }

    @DeleteMapping("/{studentId}/group/{groupId}")
    public StudentDto removeStudentFromGroup(@PathVariable Long studentId, @PathVariable Long groupId){
        return studentService.removeStudentFromGroup(studentId, groupId);
    }
}
