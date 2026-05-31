# UML Use Case Diagram

```mermaid
flowchart LR

User((User))

CreateAlarm([Create Alarm])
DeleteAlarm([Delete Alarm])
ActivateAlarm([Activate Alarm])
DeactivateAlarm([Deactivate Alarm])
ConfigureSound([Configure Sound])
SnoozeAlarm([Snooze Alarm])
ShowAlarms([Show Active Alarms])
VacationMode([Activate Vacation Mode])
DetectConflicts([Detect Alarm Conflicts])
ViewStatistics([View Sleep Statistics])

User --> CreateAlarm
User --> DeleteAlarm
User --> ActivateAlarm
User --> DeactivateAlarm
User --> ConfigureSound
User --> SnoozeAlarm
User --> ShowAlarms
User --> VacationMode
User --> DetectConflicts
User --> ViewStatistics
```