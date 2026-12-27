package models;

import enums.Category;

import java.time.LocalDate;

public class Milestones {

    private String mileStoneName;
    private boolean isDone = false;
    private LocalDate date;
    private int ageInMonths;
    private final Category category;

    public Milestones(String mileStoneName, Category category) {
        this.mileStoneName = mileStoneName;
        this.category = category;
    }

    public void markAsDone(LocalDate date, int ageInMonths) {
        this.date = date;
        this.ageInMonths = ageInMonths;
        this.isDone = true;
    }

    public String getMileStoneName() {
        return mileStoneName;
    }

    public boolean isDone() {
        return isDone;
    }

    public LocalDate getDate() {
        return date;
    }

    public int getAgeInMonths() {
        return ageInMonths;
    }

    public Category getCategory() {
        return category;
    }
}




