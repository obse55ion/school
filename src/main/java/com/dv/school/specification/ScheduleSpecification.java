package com.dv.school.specification;

import com.dv.school.dto.ScheduleFilter;
import com.dv.school.entity.Schedule;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public final class ScheduleSpecification {

    private ScheduleSpecification() {
    }

    public static Specification<Schedule> filter(ScheduleFilter filter) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (filter.groupId() != null) {
                predicates.add(
                        cb.equal(
                                root.get("studyGroup").get("id"),
                                filter.groupId()
                        )
                );
            }

            if (filter.teacherId() != null) {
                predicates.add(
                        cb.equal(
                                root.get("teacher").get("id"),
                                filter.teacherId()
                        )
                );
            }

            if (filter.courseId() != null) {
                predicates.add(
                        cb.equal(
                                root.get("course").get("id"),
                                filter.courseId()
                        )
                );
            }

            if (filter.dateFrom() != null) {
                predicates.add(
                        cb.greaterThanOrEqualTo(
                                root.get("startDate"),
                                filter.dateFrom()
                        )
                );
            }

            if (filter.dateTo() != null) {
                predicates.add(
                        cb.lessThanOrEqualTo(
                                root.get("endDate"),
                                filter.dateTo()
                        )
                );
            }

            return cb.and(predicates.toArray(Predicate[]::new));
        };
    }
}