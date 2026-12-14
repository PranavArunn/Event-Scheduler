
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.time.format.DateTimeParseException;

public class EventScheduler {
    private List<Event> events;
    private Scanner scanner;

    public EventScheduler() {

        events = new ArrayList<>();
        scanner = new Scanner(System.in);


    }

    public void run() {
        boolean running = true;
        while (running) {

            System.out.println("\n=== Event Scheduler ===");
            System.out.println("1. Add Event");
            System.out.println("2. Display All Events");
            System.out.println("3. Show Time Until Event");
            System.out.println("4. Convert Event Time to Different Timezone");
            System.out.println("5. Find Upcoming Events");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
         try {
             int choice = Integer.parseInt(scanner.nextLine());


             switch (choice) {
                 case 1:

                     addEvent();
                     break;
                 case 2:
                     displayAllEvents();
                     break;
                 case 3:
                     showTimeUntilEvent();
                     break;
                 case 4:
                     convertEventTime();
                     break;
                 case 5:
                     findUpcomingEvents();
                     break;
                 case 6:
                     running = false;
                     System.out.println("Exiting the Event Scheduler. Goodbye!");
                     break;
                 default:
                     System.out.println("Invalid choice. Please try again.");
             }

         }catch(NumberFormatException e){
             System.out.println("Number only to be entered" + e.getMessage());
         }
        }
    }

    private void addEvent() {

        try{
            System.out.println("Enter the name : -");
            String name = scanner.nextLine();
            System.out.println("Enter the date and time in the format : yyyy-MM-dd HH:mm");
            String Datentime = scanner.nextLine();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
            LocalDateTime datentime = LocalDateTime.parse(Datentime, formatter);

            System.out.println("Enter the Time Zone: ");
            String timezone = scanner.nextLine();
            ZoneId id = ZoneId.of(timezone);
            ZonedDateTime dateTime = ZonedDateTime.of(datentime, id);
            System.out.println("Enter the hours :- ");
            int h = Integer.parseInt(scanner.nextLine());
            System.out.println("Enter the minutes :-");
            int m = Integer.parseInt(scanner.nextLine());
            Duration duration = Duration.ofHours(h).plusMinutes(m);

            Event event = new Event(name, dateTime, duration);
            events.add(event);
            System.out.println("Event added");
        }catch(DateTimeParseException e){
            System.out.println("Invalid date format. Use yyyy-MM-dd HH:mm");

        }catch (DateTimeException e){
            System.out.println("Invalid Timezone format. Example: Asia/Dubai");

        }catch (NumberFormatException e){
            System.out.println("Hours and minutes must be numbers");
        }

    }

    private void displayAllEvents() {

        if(events.isEmpty()){
            System.out.println("No event has been added.");
            return;
        }

        try{
            System.out.println("Enter date pattern:  ");
            String format = scanner.nextLine();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format);
            for(int i = 0; i < events.size(); i++){
                System.out.println(events.get(i).getEvent_name());
                System.out.println(events.get(i).getDateTime().format(formatter));
                System.out.print( " Duration: "+ events.get(i).getDuration().toHours() + " hours " + events.get(i).getDuration().toMinutesPart() + " minutes\n");
                System.out.println(events.get(i).getTimeZone());
            }

        }catch(IllegalArgumentException e){
            System.out.println("Invalid Date Pattern." + e.getMessage());
        }




    }

    private void showTimeUntilEvent() {

        if(events.isEmpty()){
            System.out.println("No events added");
            return;
        }
        Event event = eventnames();
        if(event == null){
            return;
        }
        Duration remaining = event.calculatetime();

        if(remaining.isNegative()){
            System.out.println("Event has already passed");
        }
        else{
            System.out.println("Time until " + event.getEvent_name() + ": " + remaining.toDays() + " days, " + remaining.toHoursPart() + " hours," + remaining.toMinutesPart() + " minutes");
        }

    }

    private void convertEventTime() {

         if(events.isEmpty()){
             System.out.println("No events added");
             return;
         }
         Event event = eventnames();
         if(event == null){
             return;
         }
        System.out.println("Enter the target timezone :-");

         try{
             String timezone = scanner.nextLine();
             ZoneId id = ZoneId.of(timezone);
             ZonedDateTime eventtime = event.convertTimeZone(id);
             DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm z");
             System.out.println("Original time: " + event.getDateTime().format(formatter) + " Converted Time :-" + eventtime.format(formatter));
         }catch(DateTimeException e){
             System.out.println("Invalid Timezone " + e.getMessage());
         }





    }

    private void findUpcomingEvents() {
        if(events.isEmpty()){
            System.out.println("No events added");
            return;
        }

        try{
            System.out.println("Enter Number of days");
            int number_of_days = Integer.parseInt(scanner.nextLine());
            if(number_of_days < 0){
                System.out.println("Cannot be negative");
                return;
            }
            ZonedDateTime currentime = ZonedDateTime.now();
            ZonedDateTime cuttoff = currentime.plusDays(number_of_days);
            boolean flag = false;
            for(Event event: events){

                if(event.getDateTime().isAfter(currentime) && event.getDateTime().isBefore(cuttoff)){
                    System.out.println(event.getEvent_name() + " - " + event.Format("dd/MM/yyyy HH:mm z"));
                    flag = true;
                }

            }

            if(!flag){
                System.out.println("No upcoming events in the next " + number_of_days + " days");

            }
        }catch (NumberFormatException e){
            System.out.println("Enter only Integers " + e.getMessage());
        }


    }

    private Event eventnames(){


            for(int i = 0; i < events.size(); i++){
                System.out.println((i+1) + " " + events.get(i).getEvent_name());
            }

            System.out.println("Select an Event: -");
            try{
            int input = Integer.parseInt(scanner.nextLine());
            if(input >= 1 && input <= events.size()){
                int index = input-1;
                return events.get(index);
            }
                System.out.println("Incorrect Input");

        }catch (NumberFormatException e){
            System.out.println("Please enter an Integer");
        }

        return null;
    }

    public static void main(String[] args) {

        EventScheduler scheduler = new EventScheduler();
        scheduler.run();
    }
}



