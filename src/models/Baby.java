package models;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class Baby {
    private final String name;
    private final LocalDate birthDate;
    private final List<Milestones> motorMilestones;
    private final List<Milestones> socialMilestones;
    private final List<Taste> tastes;
    private final List<Measurement> measurements = new ArrayList<>();
    private final List<Memories> memoriesList = new ArrayList<>();


    public Baby(String name, LocalDate birthDate,
                List<Milestones> motorMilestones,
                List<Milestones> socialMilestones,
                List<Taste> tastes) {
        this.name = name;
        this.birthDate = birthDate;
        this.motorMilestones = motorMilestones;
        this.socialMilestones = socialMilestones;
        this.tastes = tastes;
    }

    public String getName() {
        return name;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public List<Milestones> getMotorMilestones() {
        return motorMilestones;
    }

    public List<Milestones> getSocialMilestones() {
        return socialMilestones;
    }

    public List<Taste> getTastes() {
        return tastes;
    }

    public int getAgeInMonths() {
        return getAgeInMonthsAt(LocalDate.now());
    }

    public int getAgeInMonthsAt(LocalDate date) {
        return (int) ChronoUnit.MONTHS.between(birthDate, date);
    }

    public void addMeasurement(Measurement measurement) {
        measurements.add(measurement);
    }

    public List<Measurement> getMeasurements() {
        return measurements;
    }

    public List<Memories> getMemoriesList() {
        return memoriesList;
    }
    public void addMemories(Memories memories) {
        memoriesList.add(memories);
    }

    }

