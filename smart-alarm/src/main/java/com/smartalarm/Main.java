package com.smartalarm;

import com.smartalarm.model.Alarm;
import com.smartalarm.service.AlarmManager;
import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Alarm alarm1 = new Alarm("Despertarse", LocalTime.of(7, 30), Set.of(DayOfWeek.MONDAY, DayOfWeek.TUESDAY));
        Alarm alarm2 = new Alarm("Ir al gimnasio", LocalTime.of(18, 0),
                Set.of(DayOfWeek.MONDAY, DayOfWeek.WEDNESDAY, DayOfWeek.FRIDAY));
        AlarmManager manager = new AlarmManager();
        manager.addAlarm(alarm1);
        manager.addAlarm(alarm2);
        alarm2.deactivate();
        manager.showAlarms();
    }
}
