package Midterm;

import java.time.LocalDate;

public class Event {
    String name;
    String description;
    LocalDate date;
    boolean isDone;

    public Event(String name,String description,LocalDate date) {
        this.name = name;
        this.description = description;
        this.date = date;
        this.isDone = false;
    }

        public void markAsDone(){
            this.isDone=true;

        }

    @Override
    public String toString() {
        return "Name: " + name + ", Description: " + description + ", Date: " + date + ", Is Done: " + isDone;
    }
}


