# Event Scheduler - Project of course IBM Java Developer

A menu-driven Java console app for scheduling events across timezones, built with the `java.time` API.

Made by Pranav Arun.

## Features

- Add an event with a name, date and time, timezone and duration
- Display all events using a date pattern of your choice
- See the time remaining until an event
- Convert an event's time to another timezone
- Find upcoming events within a given number of days

## Requirements

- JDK 9 or later

## How to run

```bash
javac Event.java EventScheduler.java
java EventScheduler
```

## Input formats

| Input | Format | Example |
|---|---|---|
| Date and time | `yyyy-MM-dd HH:mm` | `2027-01-15 18:00` |
| Timezone | Zone ID | `Asia/Dubai`, `Europe/London` |
| Duration | Hours, then minutes | `2`, `30` |
| Display pattern | `DateTimeFormatter` pattern | `dd/MM/yyyy HH:mm` |

## Project structure

- `Event.java`: event data, formatting, countdown and timezone conversion
- `EventScheduler.java`: menu and user interaction

## Limitations

Events are kept in memory and are lost when the program exits.
