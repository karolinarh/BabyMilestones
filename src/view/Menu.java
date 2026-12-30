package view;

import controller.BabyMenuHandler;
import controller.MainMenuOption;
import model.Baby;
import java.util.Scanner;

public class Menu {
    private final Scanner scanner = new Scanner(System.in);
    private final MainMenuOption menuOption = new MainMenuOption(scanner);
    private final BabyMenuHandler babyMenuHandler = new BabyMenuHandler(scanner);


    public void mainMenu() {
        while (true) {
            System.out.println("\n--- Baby++ ---");
            System.out.println("1. Register child");
            System.out.println("2. Select child");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().toLowerCase().trim();

            switch (choice) {
                case "1":
                    menuOption.registerBaby();
                    break;
                case "2":
                    Baby selectedBaby = menuOption.chooseBaby();
                    if (selectedBaby != null) {
                        babyMenu(selectedBaby);
                    }
                    break;
                case "3":
                    return;

                default:
                    System.out.println("Invalid choice. Please enter 1, 2 or 3!");
                    break;
            }
        }
    }

    private void babyMenu(Baby baby) {
        while (true) {
            System.out.println("--- " + baby.getName() + ", " + baby.getAgeInMonths() + " months ---");
            System.out.println("1. Milestones");
            System.out.println("2. Growth measurement");
            System.out.println("3. Tasted flavor");
            System.out.println("4. Memories");
            System.out.println("5. Back to main menu");
            System.out.print("Choose an option: ");

            String babyChoice = scanner.nextLine().toLowerCase().trim();

            switch (babyChoice) {
                case "1":
                    milestoneMenu(baby);
                    break;
                case "2":
                    growthMenu(baby);
                    break;
                case "3":
                     flavourMenu(baby);
                    break;
                case "4":
                    memoryMenu(baby);
                    break;
                case "5":
                   return;
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 5!");
                    break;
            }
        }
    }


    private void milestoneMenu(Baby baby) {
        while (true) {
            System.out.println("\n--- Milestones ---");
            System.out.println("1. Motor developmental milestones");
            System.out.println("2. Social milestones");
            System.out.println("3. See list of completed milestones");
            System.out.println("3. Back");
            System.out.print("Choose an option: ");

            String category = scanner.nextLine().trim();

            switch (category) {
                case "1":
                    babyMenuHandler.registerCompletedMilestone(baby, baby.getMotorMilestones());
                    break;
                case "2":
                    babyMenuHandler.registerCompletedMilestone(baby, baby.getSocialMilestones());
                    break;

                case "3":
                    babyMenuHandler.showCompletedMilestones(baby);
                    break;
                case "4":
                    return;
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 4!");
                    break;
            }
        }
    }

    private void growthMenu(Baby baby) {
        while (true) {
            System.out.println("\n--- Growth measures ---");
            System.out.println("1. Register growth measurement");
            System.out.println("2. See all registered measurements");
            System.out.println("3. Back");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    babyMenuHandler.registerMeasurement(baby);
                    break;
                case "2":
                   babyMenuHandler.showMeasurements(baby);
                    break;
                case "3":
                    return;
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 3!");
                    break;
            }
        }

    }

    private void flavourMenu(Baby baby) {
        while (true) {
            System.out.println("\n--- Flavours ---");
            System.out.println("1. Register tasted flavour");
            System.out.println("2. See list of tasted flavours");
            System.out.println("3. Add own flavour");
            System.out.println("4. Back");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    babyMenuHandler.registerTastedFlavour(baby);
                    break;
                case "2":
                    babyMenuHandler.showTastedFlavours(baby);
                    break;
                case "3":
                    babyMenuHandler.addOwnFlavour(baby);
                    break;
                case "4":
                    return;
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 4!");
                    break;
            }
        }
    }

    private void memoryMenu(Baby baby) {
        while (true) {
            System.out.println("\n--- Memories ---");
            System.out.println("1. Add new memory");
            System.out.println("2. See list of all memories");
            System.out.println("3. Back");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    babyMenuHandler.addNewMemory(baby);
                    break;
                case "2":
                    babyMenuHandler.showAllMemories(baby);
                    break;
                case "3":
                    return;
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 3!");
                    break;
            }
        }
    }
}
