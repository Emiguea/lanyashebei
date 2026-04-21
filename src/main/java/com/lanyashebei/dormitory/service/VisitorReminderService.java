package com.lanyashebei.dormitory.service;

import com.lanyashebei.dormitory.entity.Visitor;
import com.lanyashebei.dormitory.entity.VisitorReminder;
import com.lanyashebei.dormitory.repository.VisitorReminderRepository;
import com.lanyashebei.dormitory.repository.VisitorRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class VisitorReminderService {
    
    private static final Logger logger = LoggerFactory.getLogger(VisitorReminderService.class);
    
    @Autowired
    private VisitorRepository visitorRepository;
    
    @Autowired
    private VisitorReminderRepository reminderRepository;
    
    private static final int REMINDER_INTERVAL_MINUTES = 30;
    
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    
    @Transactional
    public void checkAndSendReminders() {
        logger.info("开始检查超时访客提醒任务");
        
        LocalDateTime now = LocalDateTime.now();
        List<Visitor> overdueVisitors = visitorRepository.findOverdueVisitors(now);
        
        logger.info("发现 {} 个超时访客", overdueVisitors.size());
        
        for (Visitor visitor : overdueVisitors) {
            processVisitorReminder(visitor, now);
        }
        
        logger.info("超时访客提醒任务完成");
    }
    
    @Transactional
    protected void processVisitorReminder(Visitor visitor, LocalDateTime now) {
        if (visitor.getReminderCount() == null) {
            visitor.setReminderCount(0);
        }
        
        boolean needsReminder = shouldSendReminder(visitor, now);
        
        if (!needsReminder) {
            return;
        }
        
        long overdueMinutes = visitor.getOverdueMinutes();
        VisitorReminder.ReminderType reminderType = determineReminderType(visitor.getReminderCount());
        
        String message = buildReminderMessage(visitor, overdueMinutes, reminderType);
        
        VisitorReminder reminder = new VisitorReminder();
        reminder.setVisitor(visitor);
        reminder.setReminderType(reminderType);
        reminder.setReminderTime(now);
        reminder.setOverdueMinutes(overdueMinutes);
        reminder.setMessage(message);
        reminder.setRead(false);
        
        reminderRepository.save(reminder);
        
        visitor.setOverdue(true);
        visitor.setReminderCount(visitor.getReminderCount() + 1);
        visitor.setLastReminderTime(now);
        
        visitorRepository.save(visitor);
        
        logger.warn("发送访客超时提醒: 访客姓名={}, 来访编号={}, 超时时间={}分钟, 提醒类型={}",
                visitor.getName(),
                visitor.getVisitNo(),
                overdueMinutes,
                reminderType.getDescription());
    }
    
    private boolean shouldSendReminder(Visitor visitor, LocalDateTime now) {
        LocalDateTime lastReminderTime = visitor.getLastReminderTime();
        
        if (lastReminderTime == null) {
            return true;
        }
        
        return lastReminderTime.plusMinutes(REMINDER_INTERVAL_MINUTES).isBefore(now);
    }
    
    private VisitorReminder.ReminderType determineReminderType(int reminderCount) {
        if (reminderCount == 0) {
            return VisitorReminder.ReminderType.FIRST_REMINDER;
        } else if (reminderCount >= 3) {
            return VisitorReminder.ReminderType.URGENT_REMINDER;
        } else {
            return VisitorReminder.ReminderType.SUBSEQUENT_REMINDER;
        }
    }
    
    private String buildReminderMessage(Visitor visitor, long overdueMinutes, VisitorReminder.ReminderType type) {
        StringBuilder sb = new StringBuilder();
        
        sb.append("[")
          .append(type.getDescription())
          .append("] 访客 ")
          .append(visitor.getName());
        
        if (visitor.getPhone() != null && !visitor.getPhone().isEmpty()) {
            sb.append("(").append(visitor.getPhone()).append(")");
        }
        
        sb.append(" 已超时未离");
        
        sb.append("。预计离开时间: ")
          .append(visitor.getExpectedLeaveTime().format(formatter));
        
        if (overdueMinutes > 0) {
            long hours = overdueMinutes / 60;
            long minutes = overdueMinutes % 60;
            sb.append("，已超时 ");
            if (hours > 0) {
                sb.append(hours).append("小时");
            }
            if (minutes > 0) {
                sb.append(minutes).append("分钟");
            }
        }
        
        if (visitor.getDormitory() != null) {
            sb.append("。访问宿舍: ")
              .append(visitor.getDormitory().getBuilding().getBuildingName())
              .append(" ")
              .append(visitor.getDormitory().getRoomNo());
        }
        
        if (visitor.getVisitPurpose() != null && !visitor.getVisitPurpose().isEmpty()) {
            sb.append("。来访目的: ").append(visitor.getVisitPurpose());
        }
        
        return sb.toString();
    }
    
    public List<VisitorReminder> getUnreadReminders() {
        return reminderRepository.findByIsReadOrderByReminderTimeDesc(false);
    }
    
    public List<VisitorReminder> getRecentUnreadReminders(int limit) {
        return reminderRepository.findTop10ByIsReadOrderByReminderTimeDesc(false).stream()
                .limit(limit)
                .collect(java.util.stream.Collectors.toList());
    }
    
    public long getUnreadCount() {
        return reminderRepository.countUnread();
    }
    
    @Transactional
    public void markAsRead(Long reminderId) {
        reminderRepository.findById(reminderId).ifPresent(reminder -> {
            reminder.setRead(true);
            reminder.setReadTime(LocalDateTime.now());
            reminderRepository.save(reminder);
        });
    }
    
    @Transactional
    public void markAllAsRead() {
        List<VisitorReminder> unread = reminderRepository.findByIsReadOrderByReminderTimeDesc(false);
        for (VisitorReminder reminder : unread) {
            reminder.setRead(true);
            reminder.setReadTime(LocalDateTime.now());
            reminderRepository.save(reminder);
        }
    }
    
    public List<VisitorReminder> getRemindersByVisitor(Visitor visitor) {
        return reminderRepository.findByVisitorOrderByReminderTimeDesc(visitor);
    }
}
