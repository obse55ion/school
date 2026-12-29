package com.dv.school.controller;

import com.dv.school.dto.course.CourseCreateDto;
import com.dv.school.dto.course.CourseDto;
import com.dv.school.service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/course")
public class CourseController {

    private final CourseService courseService;

    @GetMapping
    public Page<CourseDto> getAllCourse(Pageable pageable){
        return courseService.findAllCourse(pageable);
    }

    @GetMapping("/teacher/{teacherId}")
    public Page<CourseDto> getCoursesByTeacherId(@PathVariable Long teacherId, Pageable pageable){
        return courseService.findAllByTeacherId(teacherId, pageable);
    }

    @GetMapping("/{id}")
    public CourseDto getCourseById(@PathVariable Long id){
        return courseService.findCourseById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CourseDto createCourse(@RequestBody @Valid CourseCreateDto courseCreateDto){
        return courseService.createCourse(courseCreateDto);
    }

    @PutMapping("/{id}")
    public CourseDto updateCourse(@PathVariable Long id, @RequestBody @Valid CourseCreateDto courseCreateDto){
        return courseService.updateCourse(id, courseCreateDto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCourse(@PathVariable Long id){
        courseService.deleteCourse(id);
    }
}
