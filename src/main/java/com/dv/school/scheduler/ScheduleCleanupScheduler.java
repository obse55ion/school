package com.dv.school.scheduler;

import com.dv.school.service.ScheduleService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class ScheduleCleanupScheduler {

    private final ScheduleService scheduleService;

    @Scheduled(cron = "${app.schedule.cleanup-cron}")
    public void cleanupOldSchedules() {
        int deletedCount = scheduleService.deleteOldSchedules();

        log.info("Удалено устаревших занятий: {}", deletedCount);
    }
}