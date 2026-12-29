CREATE TABLE group_courses (
    group_id BIGINT NOT NULL,
    course_id BIGINT NOT NULL,
    CONSTRAINT pk_group_courses PRIMARY KEY (group_id, course_id),
    CONSTRAINT fk_group_courses_group FOREIGN KEY (group_id) REFERENCES study_groups (id),
    CONSTRAINT fk_group_courses_course FOREIGN KEY (course_id) REFERENCES course (id)
);


