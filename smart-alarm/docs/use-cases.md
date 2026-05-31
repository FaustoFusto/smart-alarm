# Use Case Specifications

---

## UC-01 Create Alarm

### Description
The user creates a new alarm with a label, time, repeat days, and sound profile.

### Actors
- User

### Preconditions
- The application is running.

### Main Flow
1. User selects create alarm.
2. User enters alarm information.
3. System stores the alarm.
4. Alarm appears in the alarm list.

### Postconditions
- Alarm is successfully created.

---

## UC-02 Snooze Alarm

### Description
The user snoozes an active alarm.

### Actors
- User

### Preconditions
- An alarm is currently active.

### Main Flow
1. Alarm rings.
2. User selects snooze.
3. System delays the alarm for configured minutes.

### Postconditions
- Alarm time is postponed.

---

## UC-03 Activate Vacation Mode

### Description
The system disables all alarms temporarily.

### Actors
- User

### Preconditions
- There are active alarms.

### Main Flow
1. User activates vacation mode.
2. System deactivates all alarms.

### Postconditions
- All alarms become inactive.

---

## UC-04 Detect Alarm Conflicts

### Description
The system checks if alarms are scheduled too close together.

### Actors
- System

### Preconditions
- Multiple alarms exist.

### Main Flow
1. System analyzes alarm times.
2. System detects overlaps/conflicts.
3. System displays warning message.

### Postconditions
- Conflicts are reported.

---

## UC-05 View Sleep Statistics

### Description
The user checks sleep-related statistics.

### Actors
- User

### Preconditions
- Alarm usage data exists.

### Main Flow
1. User opens statistics section.
2. System displays snoozes and alarms triggered.

### Postconditions
- Statistics are shown.