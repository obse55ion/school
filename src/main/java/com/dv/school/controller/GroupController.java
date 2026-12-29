package com.dv.school.controller;

import com.dv.school.dto.group.GroupCreateDto;
import com.dv.school.dto.group.GroupDto;
import com.dv.school.service.GroupService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/group")
public class GroupController {

    private final GroupService groupService;

    @GetMapping
    public Page<GroupDto> getAllGroup(Pageable pageable){
        return groupService.findAllGroups(pageable);
    }

    @GetMapping("/{id}")
    public GroupDto getGroupById(@PathVariable Long id){
        return groupService.findGroupById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GroupDto createGroup(@RequestBody @Valid GroupCreateDto groupCreateDto){
        return groupService.createGroup(groupCreateDto);
    }

    @PutMapping("/{id}")
    public GroupDto updateGroup(@PathVariable Long id, @RequestBody @Valid GroupCreateDto groupCreateDto){
        return groupService.updateGroup(id, groupCreateDto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteGroup(@PathVariable Long id){
        groupService.deleteGroup(id);
    }

    @PutMapping("/{groupId}/course/{courseId}")
    public GroupDto addGroupToCourse(@PathVariable Long groupId, @PathVariable Long courseId){
        return groupService.addGroupToCourse(groupId, courseId);
    }

    @DeleteMapping("/{groupId}/course/{courseId}")
    public GroupDto removeGroupFromCourse(@PathVariable Long groupId, @PathVariable Long courseId){
        return groupService.removeGroupFromCourse(groupId, courseId);
    }
}
