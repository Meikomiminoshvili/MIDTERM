package Midterm;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class CalendarApp {
     ArrayList<Event> events = new ArrayList<>();
     Scanner scanner = new Scanner(System.in);

    public void run() {
        String menuChoice;
        do {
            System.out.println("=== კალენდარის მენიუ ===");
            System.out.println("1. ახალი ივენთი");
            System.out.println("2. ძიება თარიღით");
            System.out.println("3. სტატუსის შეცვლა");
            System.out.println("4. ყველა ივენთის ნახვა (სორტირებით)");
            System.out.println("0. გასვლა");
            System.out.print("აირჩიეთ: ");

            menuChoice = scanner.nextLine();

            switch (menuChoice) {
                case "1":
                    addEvent();
                    break;
                case "2":
                    searchEvents();
                    break;
                case "3":
                    changeStatus();
                    break;
                case "4":
                    showAllEvents();
                    break;
                case "0":
                    System.out.println("გამოსვლა...");
                    break;
                default:
                    System.out.println("არასწორი არჩევანი!");
                    break;
            }
        } while (!menuChoice.equals("0"));
    }

    public void addEvent() {
        System.out.print("შეიყვანეთ ივენთის სახელი: ");
        String name = scanner.nextLine();

        System.out.print("შეიყვანეთ აღწერა: ");
        String description = scanner.nextLine();

        LocalDate date = null;
        while (date == null) {
            System.out.print("შეიყვანეთ თარიღი (yyyy-MM-dd): ");
            String input = scanner.nextLine();
            try {
                date = LocalDate.parse(input);
            } catch (DateTimeParseException e) {
                System.out.println("არასწორი ფორმატი! ხელახლა შეიყვანეთ.");
            }
        }

        Event event = new Event(name, description, date);
        events.add(event);

    }

    public void searchEvents() {
        System.out.print("შეიყვანეთ თარიღი ძიებისთვის (yyyy-MM-dd): ");
        String input = scanner.nextLine();
        LocalDate date = null;
        while (date == null) {
            System.out.println("შეიყვანეთ თარიღი (yyyy-MM-dd): ");
            try {
                date = LocalDate.parse(input);
            } catch (DateTimeParseException e) {
                System.out.println("არასწორი ფორმატი! ხელახლა შეიყვანეთ.");
            }

        }

        boolean found = false;
        for (Event event : events) {
            if (event.date.equals(date)) {
                System.out.println(event);
                found = true;
            }
        }
        if (!found) {
            System.out.println("ამ თარიღზე ივენთები არ მოიძებნა.");
        }
    }

    public void changeStatus() {
        System.out.println("აირჩიეთ ივენთი სტატუსის შეცვლისთვის:");
        for (int i = 0; i < events.size(); i++) {
            System.out.println((i + 1) + ". " + events.get(i));
        }


        int eventNumber = -1;
        do {
            System.out.print("შეიყვანეთ ივენთის ნომერი: ");
            try {
                eventNumber = Integer.parseInt(scanner.nextLine());
                if (eventNumber < 1 || eventNumber > events.size()) {
                    System.out.println("არასწორი ნომერი, ხელახლა შეიყვანეთ.");
                }

            } catch (NumberFormatException e) {
                System.out.println("შეიყვანეთ სწორი რიცხვი!");
                eventNumber = -1;
            }

        } while (eventNumber < 1 || eventNumber > events.size());

        Event selectedEvent = events.get(eventNumber - 1);
        selectedEvent.markAsDone();
        System.out.println("ივენთის სტატუსი შეიცვალა: " + selectedEvent);
    }

    public void showAllEvents() {
        Collections.sort(events, (e1, e2) -> e1.date.compareTo(e2.date));

        System.out.println("=== ყველა ივენთი (თარიღით სორტირებული) ===");

        for (Event event : events) {
            System.out.println(event);
        }

    }
}
















