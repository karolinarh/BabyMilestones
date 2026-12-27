package ui;

import models.Baby;

import java.util.Scanner;

public class Menu {
        private final Scanner scanner = new Scanner(System.in);
        private final MenuOption menuOption = new MenuOption(scanner);

        public void mainMenu() {
            while (true) {
                System.out.println("\n--- XXX ---");
                System.out.println("1. Register child"); //logga namn och ålder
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
                System.out.println("1. Register completed milestone");
                System.out.println("2. Register growth measurement");
                System.out.println("3. Register tasted flavor");
                System.out.println("4. Show completed milestones");
                System.out.println("5. Show tasted flavors");
                System.out.println("6. Show growth chart");
                System.out.println("7. Add custom milestone");
                System.out.println("8. Add custom flavor");
                System.out.println("9. Back to main menu");
                System.out.print("Choose an option: ");

                String babyChoice = scanner.nextLine().toLowerCase().trim();

                switch (babyChoice) {
                    case "1":
                        break;
                    case "2":
                        break;
                    case "3":

                        break;
                    case "4":
                        break;
                    case "5":
                        break;
                    case "6":
                        break;
                    case "7":
                        break;
                    case "8":
                        break;
                    case "9":
                        return;
                    default:
                        System.out.println("Invalid choice. Please enter a number between 1 and 9!");
                        break;
                }
            }
        }


        private void milstoneMenu() {
            while (true) {
                System.out.println("\n--- Milestones ---");
                System.out.println("1. Motor developmental milestones");
                System.out.println("2. Social milestones");
                System.out.println("3. Back");

                String residentChoice = scanner.nextLine().toLowerCase().trim();

                switch (residentChoice) {
                    case "1":
                        break;
                    case "2":
                        break;
                    case "3":
                        return;

                    default:
                        System.out.println("Invalid choice. Please enter 1, 2 or 3");
                        break;
                }
            }
        }
    }

