
package com.smartalarm.model;

import com.smartalarm.sound.SoundProfile;
import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.Set;
import java.util.UUID;

public class Alarm {

    private UUID id;
    private String label;
    private LocalTime time;
    private boolean active;
    private Set<DayOfWeek> repeatDays;
    private SoundProfile soundProfile;

    public Alarm(String label, LocalTime time, Set<DayOfWeek> repeatDays, SoundProfile soundProfile) {
        this.soundProfile = soundProfile;
        this.id = UUID.randomUUID();
        this.label = label;
        this.time = time;
        this.repeatDays = repeatDays;
        this.active = true;
    }

    public void activate() {
        this.active = true;
    }

    public void deactivate() {
        this.active = false;
    }

    public UUID getId() {
        return id;
    }

    public String getLabel() {
        return label;
    }

    public LocalTime getTime() {
        return time;
    }

    public boolean isActive() {
        return active;
    }

    public Set<DayOfWeek> getRepeatDays() {
        return repeatDays;
    }

    public SoundProfile getSoundProfile() {
        return soundProfile;
    }

    @Override
    public String toString() {
        return "Alarm{" +
                "label=" + label +
                ", time=" + time +
                ", active=" + active +
                ", soundProfile=" + soundProfile +
                '}';
    }

}
