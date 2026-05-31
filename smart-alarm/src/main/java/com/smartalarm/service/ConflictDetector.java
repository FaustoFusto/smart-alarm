package com.smartalarm.service;

import com.smartalarm.model.Alarm;
import java.time.Duration;
import java.time.LocalTime;
import java.util.List;

public class ConflictDetector {
    private static final int MINIMUM_MINUTES_BETWEEN_ALARMS = 10;

    public void detectConflicts(List<Alarm> alarms) {
        for (int i = 0; i < alarms.size(); i++) {
            for (int j = i + 1; j < alarms.size(); j++) {
                Alarm alarm1 = alarms.get(i);
                Alarm alarm2 = alarms.get(j);
                LocalTime time1 = alarm1.getTime();
                LocalTime time2 = alarm2.getTime();
                long difference = Math.abs(Duration.between(time1, time2).toMinutes());
                if (difference < MINIMUM_MINUTES_BETWEEN_ALARMS) {
                    System.out.println("Conflict detected between " + alarm1.getLabel() + " and " + alarm2.getLabel());
                }
            }
        }
    }
}