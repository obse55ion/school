CREATE TABLE student_groups (
    student_id BIGINT NOT NULL,
    group_id BIGINT NOT NULL,
    CONSTRAINT pk_student_groups PRIMARY KEY (student_id, group_id),
    CONSTRAINT fk_student_groups_student FOREIGN KEY (student_id) REFERENCES student (id),
    CONSTRAINT fk_student_groups_group FOREIGN KEY (group_id) REFERENCES study_groups (id)
);

