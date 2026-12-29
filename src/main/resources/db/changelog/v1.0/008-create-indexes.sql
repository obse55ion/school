CREATE INDEX idx_student_groups_group ON student_groups (group_id);
CREATE INDEX idx_group_courses_course ON group_courses (course_id);
CREATE INDEX idx_course_teacher ON course (teacher_id);
CREATE INDEX idx_schedule_group_start ON schedule (group_id, start_date);
CREATE INDEX idx_schedule_teacher_start ON schedule (teacher_id, start_date);
CREATE INDEX idx_schedule_course_start ON schedule (course_id, start_date);
CREATE INDEX idx_schedule_end ON schedule (end_date);
