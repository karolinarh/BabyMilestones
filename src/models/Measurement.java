package models;

import java.time.LocalDate;

public class Measurement {
    private final LocalDate date;
    private final double weight;
    private final double height;
    private final double headCircumference;
    private final int ageInMonths;


    public Measurement(LocalDate date, int ageInMonths, double weight,
                       double height, double headCircumference) {
        this.date = date;
        this.ageInMonths = ageInMonths;
        this.weight = weight;
        this.height = height;
        this.headCircumference = headCircumference;
    }

    public int getAgeInMonths() {
        return ageInMonths;
    }

    public LocalDate getDate() {
        return date;
    }

    public double getWeight() {
        return weight;
    }

    public double getHeight() {
        return height;
    }

    public double getHeadCircumference() {
        return headCircumference;
    }

    @Override
    public String toString() {
        return ageInMonths + " months (" + date + ")" +
                ": weight " + weight + " kg" +
                ", height " + height + " cm" +
                ", head circumference " + headCircumference + " cm";
    }
}
