package models;

import java.time.LocalDate;

public class Memories {
    private final LocalDate date;
    private final String note;

    public Memories(LocalDate date, String note) {
        this.date = date;
        this.note = note;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getNote() {
        return note;
    }

    public String describe(Baby baby) {
        int ageInMonths = baby.getAgeInMonthsAt(date);
        return date + " (" + ageInMonths + " months): " + note;
    }
}