package com.vikash.notification_service.scheduler;

import com.vikash.notification_service.service.NotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@RequiredArgsConstructor
public class ReminderScheduler {

    private final NotificationService notificationService;

    //@Scheduled(cron = "*/10 * * * * *")
    public void sendReminder() {
        log.info("Running scheduled reminder generation...");
        notificationService.generateReminder();
    }
}