package ui;

import models.Baby;
import models.Milestones;
import service.MileStoneService;
import service.TasteService;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BabyMenuHandler {
    private Scanner scanner;
    private final MileStoneService mileStoneService = new MileStoneService();
    private final TasteService tasteService = new TasteService();
    private final List<Baby> babies = new ArrayList<>();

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
}