package controller;

import model.*;
import service.MilestoneService;
import service.TasteService;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BabyMenuHandler {
    private Scanner scanner;
    private final MilestoneService mileStoneService = new MilestoneService();
    private final TasteService tasteService = new TasteService();
    private final List<Baby> babies = new ArrayList<>();
    private final List<String> flavours = new ArrayList<>(List.of("Banana", "Carrot", "Avocado"));

    public BabyMenuHandler(Scanner scanner) {
        this.scanner = scanner;
    }


    public void registerCompletedMilestone(Baby baby, List<Milestones> milestones) {
        showMilestones(milestones);

        System.out.print("Choose a milestone: ");
        int choice;
        try {
            choice = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
            return;
        }
        if (choice < 1 || choice > milestones.size()) {
            System.out.println("Invalid choice, try again");
            return;
        }
        Milestones selected = milestones.get(choice - 1);

        System.out.print("Date completed (YYYY-MM-DD): ");
        LocalDate date;
        try {
            date = LocalDate.parse(scanner.nextLine().trim());
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date. Please use the format YYYY-MM-DD.");
            return;
        }
        if (date.isBefore(baby.getBirthDate()) || date.isAfter(LocalDate.now())) {
            System.out.println("Invalid date. Must be between birth date and today.");
            return;
        }

        selected.markAsDone(date, baby.getAgeInMonthsAt(date));
        System.out.println(selected.getMileStoneName() + " completed at " + selected.getAgeInMonths() + " months");
    }

    private void showMilestones(List<Milestones> milestones) {
        for (int i = 0; i < milestones.size(); i++) {
            Milestones milestone = milestones.get(i);
            String status = milestone.isDone() ? "[DONE]" : "[NOT DONE]";
            System.out.println((i + 1) + ". " + milestone.getMileStoneName() + " " + status);
        }
    }

    public void registerMeasurement(Baby baby) {

        System.out.print("Enter date of measurement (YYYY-MM-DD): ");
        LocalDate date;
        try {
            date = LocalDate.parse(scanner.nextLine().trim());
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date. Please use the format YYYY-MM-DD.");
            return;
        }
        if (date.isBefore(baby.getBirthDate()) || date.isAfter(LocalDate.now())) {
            System.out.println("Invalid date. Must be between birth date and today.");
            return;
        }
        double weight;
        double height;
        double headCircumference;
        try {
            System.out.print("Weight (kg): ");
            weight = Double.parseDouble(scanner.nextLine().trim());
            System.out.print("Height (cm): ");
            height = Double.parseDouble(scanner.nextLine().trim());
            System.out.print("Head circumference (cm): ");
            headCircumference = Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
            return;
        }
        if (weight <= 0 || height <= 0 || headCircumference <= 0) {
            System.out.println("Invalid input. Values must be greater than 0.");
            return;
        }

        Measurement measurement = new Measurement(
                date,
                baby.getAgeInMonthsAt(date),
                weight,
                height,
                headCircumference
        );

        baby.addMeasurement(measurement);
        System.out.println("Measurement saved: " + measurement);
    }

   public void showMeasurements(Baby baby) {
        if (baby.getMeasurements().isEmpty()) {
            System.out.println("No measurements registered yet.");
            return;
        }

        System.out.println("\n--- Growth measurements: " + baby.getName() + " ---");
        System.out.printf("%-10s %14s %13s %13s%n", "Date", "Age (months)", "Weight (kg)", "Height (cm)");
        System.out.println("------------------------------------------------------");

        for (Measurement m : baby.getMeasurements()) {
            int age = baby.getAgeInMonthsAt(m.getDate());
            System.out.printf("%-10s %14d %13.2f %13.1f%n", m.getDate(), age, m.getWeight(), m.getHeight());
        }
    }

    public void registerTastedFlavour(Baby baby) {
        List<Taste> tasteExperience = baby.getTastes();
        showFlavours(tasteExperience);

        System.out.print("Choose a flavour: ");
        int flavourChoice;
        try {
            flavourChoice = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
            return;
        }
        if (flavourChoice < 1 || flavourChoice > tasteExperience.size()) {
            System.out.println("Invalid choice, try again");
            return;
        }
        Taste selected = tasteExperience.get(flavourChoice - 1);

        if (selected.isTasted()) {
            System.out.println(selected.getTaste() + " is already registered.");
            return;
        }

        System.out.print("Date tasted (YYYY-MM-DD): ");
        LocalDate date;
        try {
            date = LocalDate.parse(scanner.nextLine().trim());
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date. Please use the format YYYY-MM-DD.");
            return;
        }
        if (date.isBefore(baby.getBirthDate()) || date.isAfter(LocalDate.now())) {
            System.out.println("Invalid date. Must be between birth date and today.");
            return;
        }

        System.out.print("Reaction (example: liked it, made a face): ");
        String reaction = scanner.nextLine().trim();

        selected.markAsTasted(date, baby.getAgeInMonthsAt(date), reaction);
        System.out.println(selected.getTaste() + " tasted at " + selected.getAgeInMonths()
                + " months, reaction: " + selected.getReaction());
    }

    private void showFlavours(List<Taste> tasteExperience) {
        for (int i = 0; i < tasteExperience.size(); i++) {
            Taste taste = tasteExperience.get(i);
            String status = taste.isTasted() ? "[DONE]" : "[NOT DONE]";
            System.out.println((i + 1) + ". " + taste.getTaste() + " " + status);
        }
    }

   public void showTastedFlavours(Baby baby) {
        System.out.println("--- Tasted flavors ---");
        boolean found = false;
        for (Taste taste : baby.getTastes()) {
            if (taste.isTasted()) {
                System.out.printf("%-15s%-13s%-11s%s%n",
                        taste.getTaste(),
                        taste.getDate(),
                        taste.getAgeInMonths() + " months",
                        taste.getReaction());
                found = true;
            }
        }

        if (!found) {
            System.out.println("No flavors tasted yet");
        }
    }

    public void addOwnFlavour(Baby baby) {
        System.out.print("Enter flavour: ");
        String name = scanner.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Flavour cannot be empty.");
            return;
        }

        for (Taste taste : baby.getTastes()) {
            if (taste.getTaste().equalsIgnoreCase(name)) {
                System.out.println(name + " is already in the list.");
                return;
            }
        }

        baby.getTastes().add(new Taste(name));
        System.out.println(name + " added to the list!");
    }

    public void showCompletedMilestones(Baby baby) {
        printCompleted("Completed motor milestones", baby.getMotorMilestones());
        printCompleted("Completed social milestones", baby.getSocialMilestones());
    }

    public void printCompleted(String title, List<Milestones> milestones) {
        System.out.println("\n--- " + title + " ---");
        boolean found = false;

        for (Milestones milestone : milestones) {
            if (milestone.isDone()) {
                System.out.printf("%-35s%-13s%s%n",
                        milestone.getMileStoneName(),
                        milestone.getDate(),
                        milestone.getAgeInMonths() + " months");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No milestones completed yet");
        }

    }
    public void addNewMemory(Baby baby) {
        System.out.print("Enter date of memory (YYYY-MM-DD): ");
        LocalDate date;
        try {
            date = LocalDate.parse(scanner.nextLine().trim());
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date. Please use the format YYYY-MM-DD.");
            return;
        }
        if (date.isBefore(baby.getBirthDate()) || date.isAfter(LocalDate.now())) {
            System.out.println("Invalid date. Must be between birth date and today.");
            return;
        }

        System.out.print("Describe the memory: ");
        String note = scanner.nextLine().trim();
        if (note.isEmpty()) {
            System.out.println("Memory cannot be empty.");
            return;
        }

        baby.addMemories(new Memories(date, note));
        System.out.println("New memory saved!");
    }

    public void showAllMemories(Baby baby) {
        if (baby.getMemoriesList().isEmpty()) {
            System.out.println("No memories saved yet");
            return;
        }

        for (Memories memory : baby.getMemoriesList()) {
            System.out.printf("%-13s%-11s%s%n",
                    memory.getDate(),
                    baby.getAgeInMonthsAt(memory.getDate()) + " months",
                    memory.getNote());
        }
    }
}
