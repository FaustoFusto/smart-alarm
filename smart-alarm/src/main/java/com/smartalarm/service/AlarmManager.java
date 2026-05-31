package com.smartalarm.service;

import com.smartalarm.model.Alarm;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class AlarmManager {
    private List<Alarm> alarms;

    public AlarmManager() {
        this.alarms = new ArrayList<>();
    }

    public void addAlarm(Alarm alarm) {
        alarms.add(alarm);
    }

    public void removeAlarm(UUID id) {
        alarms.removeIf(alarm -> alarm.getId().equals(id));
    }

    public List<Alarm> getAlarms() {
        return alarms;
    }

    public void showAlarms() {
        for (Alarm alarm : alarms) {
            System.out.println(alarm);
        }
    }
}
