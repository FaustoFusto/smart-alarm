package com.smartalarm.statistics;

public class SleepStatistics {
    private int totalSnoozes;
    private int totalTriggeredAlarms;

    public SleepStatistics() {
        this.totalSnoozes = 0;
        this.totalTriggeredAlarms = 0;
    }

    public void registerSnooze() {
        totalSnoozes++;
    }

    public void registerAlarmTriggered() {
        totalTriggeredAlarms++;
    }

    public void showStatistics() {
        System.out.println("===== Sleep Statistics =====");
        System.out.println("Total snoozes: " + totalSnoozes);
        System.out.println("Total alarms triggered: " + totalTriggeredAlarms);
    }
}