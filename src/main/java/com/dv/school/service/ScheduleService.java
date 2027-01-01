package com.dv.school.service;

import com.dv.school.dto.ScheduleFilter;
import com.dv.school.dto.schedule.ScheduleCreateDto;
import com.dv.school.dto.schedule.ScheduleDto;
import com.dv.school.entity.Course;
import com.dv.school.entity.Group;
import com.dv.school.entity.Schedule;
import com.dv.school.entity.Teacher;
import com.dv.school.exception.BusinessConflictException;
import com.dv.school.exception.InvalidRequestException;
import com.dv.school.mapper.ScheduleMapper;
import com.dv.school.repository.GroupRepository;
import com.dv.school.repository.ScheduleRepository;
import com.dv.school.specification.ScheduleSpecification;
import com.dv.school.utils.EntityFinder;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ScheduleService {

    private final EntityFinder entityFinder;
    private final ScheduleRepository scheduleRepository;
    private final ScheduleMapper scheduleMapper;
    private final GroupRepository groupRepository;

    private void validateDates(LocalDateTime startDate,
                               LocalDateTime endDate) {
        if (startDate == null || endDate == null) {
            throw new InvalidRequestException(
                    "Необходимо указать начало и окончание занятия"
            );
        }

        if (!startDate.isBefore(endDate)) {
            throw new InvalidRequestException(
                    "Начало занятия должно быть раньше окончания"
            );
        }
    }

    private void validateGroupEnrollment(Long groupId, Long courseId) {
        if (!groupRepository.existsByIdAndCoursesId(groupId, courseId)) {
            throw new BusinessConflictException(
                    "Группа не записана на данный курс"
            );
        }
    }

    @Transactional
    public ScheduleDto createSchedule(ScheduleCreateDto dto) {
        validateDates(dto.startDate(), dto.endDate());

        Group group = entityFinder.findGroupOrThrow(dto.groupId());
        Course course = entityFinder.findCourseOrThrow(dto.courseId());

        validateGroupEnrollment(group.getId(), course.getId());

        Schedule schedule = scheduleMapper.toEntity(dto, group, course);

        Schedule savedSchedule = scheduleRepository.save(schedule);

        return scheduleMapper.toDto(savedSchedule);
    }

    @Transactional
    public ScheduleDto updateSchedule(Long id, ScheduleCreateDto dto) {
        Schedule schedule = entityFinder.findScheduleOrThrow(id);

        validateDates(dto.startDate(), dto.endDate());

        Group group = entityFinder.findGroupOrThrow(dto.groupId());
        Course course = entityFinder.findCourseOrThrow(dto.courseId());

        validateGroupEnrollment(group.getId(), course.getId());

        scheduleMapper.update(dto, group, course, schedule);

        return scheduleMapper.toDto(schedule);
    }

    @Transactional(readOnly = true)
    public Page<ScheduleDto> findAllSchedule(Pageable pageable){
        return scheduleRepository.findAll(pageable)
                .map(scheduleMapper::toDto);
    }

    @Transactional(readOnly = true)
    public ScheduleDto findScheduleById(Long id){
        return scheduleMapper.toDto(entityFinder.findScheduleOrThrow(id));
    }

    @Transactional(readOnly = true)
    public Page<ScheduleDto> findScheduleByTeacherId(Long teacherId, Pageable pageable){
        Teacher teacher = entityFinder.findTeacherOrThrow(teacherId);

        return scheduleRepository.findScheduleByTeacherId(teacher.getId(), pageable)
                .map(scheduleMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<ScheduleDto> findScheduleByGroupId(Long groupId, Pageable pageable){
        Group group = entityFinder.findGroupOrThrow(groupId);

        return scheduleRepository.findAllByStudyGroupId(group.getId(), pageable)
                .map(scheduleMapper::toDto);
    }
    @Transactional
    public void deleteSchedule(Long id) {
        Schedule schedule = entityFinder.findScheduleOrThrow(id);

        scheduleRepository.delete(schedule);
    }

    @Transactional
    public int deleteOldSchedules() {
        LocalDateTime cutoffDate = LocalDateTime.now().minusYears(1);

        return scheduleRepository.deleteOldSchedules(cutoffDate);
    }

    @Transactional(readOnly = true)
    public Page<ScheduleDto> findAllSchedules(
            ScheduleFilter filter,
            Pageable pageable
    ) {
        return scheduleRepository.findAll(
                ScheduleSpecification.filter(filter),
                pageable
        ).map(scheduleMapper::toDto);
    }
}
