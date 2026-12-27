package models;

import enums.Category;

import java.time.LocalDate;

public class Taste {
    private String taste;
    private boolean isTasted = false;
    private LocalDate date;
    private int ageInMonths;
    private String reaction;

    public Taste(String taste) {
        this.taste = taste;

    }

    public void markAsTasted(LocalDate date, int ageInMonths, String reaction) {
        this.date = date;
        this.ageInMonths = ageInMonths;
        this.isTasted = true;
        this.reaction = reaction;
        }

    public String getTaste() {
        return taste;
    }

    public void setTaste(String taste) {
        this.taste = taste;
    }

    public boolean isTasted() {
        return isTasted;
    }

    public void setTasted(boolean tasted) {
        isTasted = tasted;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public int getAgeInMonths() {
        return ageInMonths;
    }

    public void setAgeInMonths(int ageInMonths) {
        this.ageInMonths = ageInMonths;
    }

    public String getReaction() {
        return reaction;
    }

    public void setReaction(String reaction) {
        this.reaction = reaction;
    }
}
