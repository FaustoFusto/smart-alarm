package com.smartalarm.service;

import com.smartalarm.model.Alarm;
import java.util.List;

public class VacationMode {
    private boolean enabled;

    public VacationMode() {
        this.enabled = false;
    }

    public void activate(List<Alarm> alarms) {
        enabled = true;
        for (Alarm alarm : alarms) {
            alarm.deactivate();
        }
        System.out.println("Vacation mode activated.");
    }

    public void deactivate(List<Alarm> alarms) {
        enabled = false;
        for (Alarm alarm : alarms) {
            alarm.activate();
        }
        System.out.println("Vacation mode deactivated.");
    }

    public boolean isEnabled() {
        return enabled;
    }
}