package com.smartalarm.service;

import com.smartalarm.model.Alarm;
import java.time.LocalTime;

public class SnoozeManager {
    private int snoozeMinutes;

    public SnoozeManager(int snoozeMinutes) {
        this.snoozeMinutes = snoozeMinutes;
    }

    public LocalTime snooze(Alarm alarm) {
        LocalTime newTime = alarm.getTime().plusMinutes(snoozeMinutes);
        System.out.println("Alarm '" + alarm.getLabel() + "' snoozed until " + newTime);
        return newTime;
    }

    public int getSnoozeMinutes() {
        return snoozeMinutes;
    }
}