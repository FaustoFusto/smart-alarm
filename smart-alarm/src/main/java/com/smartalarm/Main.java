package com.smartalarm;

import com.smartalarm.statistics.SleepStatistics;
import com.smartalarm.service.ConflictDetector;
import com.smartalarm.service.VacationMode;
import com.smartalarm.service.SnoozeManager;
import com.smartalarm.model.Alarm;
import com.smartalarm.service.AlarmManager;
import com.smartalarm.sound.SoundProfile;
import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        SoundProfile morningSound = new SoundProfile("Morning Melody", 80, true);
        SoundProfile gymSound = new SoundProfile("Gym Energy", 90, false);
        Alarm alarm1 = new Alarm("Despertarse", LocalTime.of(7, 30), Set.of(DayOfWeek.MONDAY, DayOfWeek.TUESDAY),
                morningSound);
        Alarm alarm2 = new Alarm("Ir al gimnasio", LocalTime.of(7, 35),
                Set.of(DayOfWeek.MONDAY, DayOfWeek.WEDNESDAY, DayOfWeek.FRIDAY), gymSound);
        AlarmManager manager = new AlarmManager();
        SnoozeManager snoozeManager = new SnoozeManager(10);
        VacationMode vacationMode = new VacationMode();
        ConflictDetector conflictDetector = new ConflictDetector();
        SleepStatistics statistics = new SleepStatistics();

        manager.addAlarm(alarm1);
        statistics.registerAlarmTriggered();
        manager.addAlarm(alarm2);
        conflictDetector.detectConflicts(manager.getAlarms());

        alarm2.deactivate();
        snoozeManager.snooze(alarm1);
        statistics.registerSnooze();
        vacationMode.activate(manager.getAlarms());

        statistics.showStatistics();
        manager.showAlarms();
    }
}