package com.dv.school.controller;

import com.dv.school.dto.ScheduleFilter;
import com.dv.school.dto.schedule.ScheduleCreateDto;
import com.dv.school.dto.schedule.ScheduleDto;
import com.dv.school.service.ScheduleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/schedule")
public class ScheduleController {

    private final ScheduleService scheduleService;

    @GetMapping
    public Page<ScheduleDto> getAllSchedule(@ModelAttribute ScheduleFilter filter, Pageable pageable){
        if (filter.isEmpty()) {
            return scheduleService.findAllSchedule(pageable);
        }
        return scheduleService.findAllSchedules(filter, pageable);
    }

    @GetMapping("/teacher/{teacherId}")
    public Page<ScheduleDto> getScheduleByTeacherId(@PathVariable Long teacherId, Pageable pageable){
        return scheduleService.findScheduleByTeacherId(teacherId, pageable);
    }

    @GetMapping("/group/{groupId}")
    public Page<ScheduleDto> getScheduleByGroupId(@PathVariable Long groupId, Pageable pageable){
        return scheduleService.findScheduleByGroupId(groupId, pageable);
    }

    @GetMapping("/{id}")
    public ScheduleDto getScheduleById(@PathVariable Long id){
        return scheduleService.findScheduleById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ScheduleDto createSchedule(@RequestBody @Valid ScheduleCreateDto scheduleCreateDto){
        return scheduleService.createSchedule(scheduleCreateDto);
    }

    @PutMapping("/{id}")
    public ScheduleDto updateSchedule(@PathVariable Long id, @RequestBody @Valid ScheduleCreateDto scheduleCreateDto){
        return scheduleService.updateSchedule(id, scheduleCreateDto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteSchedule(@PathVariable Long id){
        scheduleService.deleteSchedule(id);
    }
}
