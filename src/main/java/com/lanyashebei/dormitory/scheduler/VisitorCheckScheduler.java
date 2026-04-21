package com.lanyashebei.dormitory.scheduler;

import com.lanyashebei.dormitory.service.VisitorReminderService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class VisitorCheckScheduler {
    
    private static final Logger logger = LoggerFactory.getLogger(VisitorCheckScheduler.class);
    
    @Autowired
    private VisitorReminderService visitorReminderService;
    
    @Scheduled(fixedRate = 300000)
    public void checkOverdueVisitors() {
        logger.debug("执行定时任务：检查超时未离访客");
        try {
            visitorReminderService.checkAndSendReminders();
        } catch (Exception e) {
            logger.error("定时任务执行失败：检查超时未离访客", e);
        }
    }
}
