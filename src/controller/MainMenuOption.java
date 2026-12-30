package controller;

import model.Baby;
import service.MilestoneService;
import service.TasteService;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MainMenuOption {
    private Scanner scanner;
    private final MilestoneService mileStoneService = new MilestoneService();
    private final TasteService tasteService = new TasteService();
    private final List<Baby> babies = new ArrayList<>();

    public MainMenuOption(Scanner scanner) {
        this.scanner = scanner;
    }

    public void registerBaby() {
        System.out.println("Name: ");
        String name = scanner.nextLine();
        System.out.print("Birth date (YYYY-MM-DD): ");
        LocalDate birthDate;
        try {
            birthDate = LocalDate.parse(scanner.nextLine().trim());
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date. Please use the format YYYY-MM-DD.");
            return;
        }
        if (birthDate.isAfter(LocalDate.now())) {
            System.out.println("Invalid date.");
            return;
        }

        Baby baby = new Baby(
                name,
                birthDate,
                mileStoneService.createMotorMilestones(),
                mileStoneService.createSocialMilestones(),
                tasteService.createTastes()
        );
        babies.add(baby);
        System.out.println(baby.getName() + ", " + baby.getAgeInMonths() + " months" + ", has been registered");
    }


    public Baby chooseBaby() {
        System.out.println("--- Registered babies ---");
        if (babies.isEmpty()) {
            System.out.println("No babies registered");
            return null;
        }

        int number = 1;
        for (Baby baby : babies) {
            System.out.println(number + ". " + baby.getName() + ", " + baby.getAgeInMonths() + " months");
            number++;
        }

        System.out.print("Choose baby: ");
        int choice;
        try {
            choice = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
            return null;
        }

        if (choice < 1 || choice > babies.size()) {
            System.out.println("Invalid choice, try again");
            return null;
        }

        return babies.get(choice - 1);
    }

}
