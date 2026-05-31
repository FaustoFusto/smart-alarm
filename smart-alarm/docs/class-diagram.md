# UML Class Diagram

```mermaid
classDiagram

class Alarm {
    -UUID id
    -String label
    -LocalTime time
    -boolean active
    -Set~DayOfWeek~ repeatDays
    -SoundProfile soundProfile

    +activate()
    +deactivate()
    +getId()
    +getLabel()
    +getTime()
    +isActive()
    +getRepeatDays()
    +getSoundProfile()
}

class SoundProfile {
    -String soundName
    -int volume
    -boolean progressiveVolume

    +getSoundName()
    +getVolume()
    +isProgressiveVolume()
}

class AlarmManager {
    -List~Alarm~ alarms

    +addAlarm(Alarm alarm)
    +removeAlarm(UUID id)
    +getAlarms()
    +showAlarms()
}

class SnoozeManager {
    -int snoozeMinutes

    +snooze(Alarm alarm)
}

class VacationMode {
    +activate(List~Alarm~ alarms)
}

class ConflictDetector {
    -int MINIMUM_MINUTES_BETWEEN_ALARMS

    +detectConflicts(List~Alarm~ alarms)
}

class SleepStatistics {
    -int totalSnoozes
    -int totalTriggeredAlarms

    +registerSnooze()
    +registerAlarmTriggered()
    +showStatistics()
}

Alarm --> SoundProfile
AlarmManager --> Alarm
SnoozeManager --> Alarm
VacationMode --> Alarm
ConflictDetector --> Alarm
```