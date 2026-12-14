// Event.java


import java.time.Duration;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;



public class Event {
    // Step 1: Declare private variables for event name, dateTime, duration, and timezone
    // Hint: Use String for name, ZonedDateTime for dateTime, Duration for duration
     private String event_name;
     private ZonedDateTime dateTime;
     private Duration duration;

    // Step 2: Create a constructor to initialize these variables
    // Hint: public Event(String name, ZonedDateTime dateTime, Duration duration)
    public Event(String event_name, ZonedDateTime dateTime, Duration duration){
        this.event_name = event_name;
        this.duration = duration;
        this.dateTime = dateTime;
    }
    // Step 3: Create getter methods for each variable
    public String getEvent_name(){
        return event_name;
    }
    public ZonedDateTime getDateTime(){
        return dateTime;
    }
    public Duration getDuration(){
        return duration;
    }
    public ZoneId getTimeZone(){
        return dateTime.getZone();
    }

    // Step 4: Create a method to format and display the event date using a specified pattern
    public String Format(String pattern ){

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);

        return dateTime.format(formatter);


    }
    // Hint: Use DateTimeFormatter.ofPattern(pattern) and dateTime.format(formatter)

    // Step 5: Create a method to calculate time remaining until the event
    public Duration calculatetime(){
        return Duration.between(ZonedDateTime.now(), dateTime);

    }
    // Hint: Use Duration.between(ZonedDateTime.now(), dateTime)

    // Step 6: Create a method to convert the event time to a different timezone
    public ZonedDateTime convertTimeZone(ZoneId id){
        return dateTime.withZoneSameInstant(id);

    }


}

