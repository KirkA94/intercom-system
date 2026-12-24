package com.intercom;

import java.util.HashMap;
import java.util.Scanner;
import com.intercom.model.Resident;

public class App {

        public static void main(String[] args) {

                Resident res1 = new Resident(1, "John Smith", "2A", "7180000001", "001");
                Resident res2 = new Resident(2, "Sarah Johnson", "3B", "7180000002", "002");
                Resident res3 = new Resident(3, "Michael Brown", "4C", "7180000003", "003");

                HashMap<String, Resident> residents = new HashMap<>();

                residents.put(res1.getAptNumber(), res1);
                residents.put(res2.getAptNumber(), res2);
                residents.put(res3.getAptNumber(), res3);

                // 1. Declare a second HashMap called directoryCodes
                HashMap<String, Resident> directoryCodes = new HashMap<>();

                // 2. Add res1 using its directory code as the key
                directoryCodes.put(res1.getDirectoryCode(), res1);
                // 3. Add res2 using its directory code as the key
                directoryCodes.put(res2.getDirectoryCode(), res2);
                // 4. Add res3 using its directory code as the key
                directoryCodes.put(res3.getDirectoryCode(), res3);

                // 1. Create a Scanner object
                Scanner scnr = new Scanner(System.in);

                /*
                 * // 5. Search for directory code "001"
                 * System.out.println(directoryCodes.get("001"));
                 * // 6. Search for directory code "002"
                 * System.out.println(directoryCodes.get("002"));
                 * // 7. Search for directory code "003"
                 * System.out.println(directoryCodes.get("003"));
                 * // 8. Search for nonexistent directory code "999"
                 * System.out.println(directoryCodes.get("999"));
                 * // 9. Print the total number of directory codes
                 * System.out.println(directoryCodes.size());
                 */

                // 2. Print a welcome message
                System.out.println("Welcome to AustinApartments !");
                boolean running = true;

                while (running) {
                        // Display the four menu options
                        System.out.println("1. Browse Apartment Directory.");
                        System.out.println("2. Enter Directory Code");
                        System.out.println("3. Call front desk");
                        System.out.println("4. Exit");
                        System.out.println("5. Administration (demo)");
                        // Ask the visitor to select an option
                        System.out.println("Select an option: ");

                        // Store their input in a String called choice
                        String choice = scnr.nextLine();
                        // Create a switch statement
                        switch (choice) {
                                // Case 1: Print "Apartment directory selected."
                                case "1":
                                        System.out.println("\nAvailable Apartments:");
                                        for (String apt : residents.keySet()) {
                                                System.out.println("Apartment " + apt);
                                        }
                                        System.out.println("Enter an Apt Number");
                                        String aptSearch = scnr.nextLine();
                                        if (residents.containsKey(aptSearch)) {
                                                System.out.println("Calling apartment " + aptSearch + "...");
                                        } else {
                                                System.out.println("Apartment not found.");
                                        }
                                        break;
                                // Case 2: Print "Directory code selected."
                                case "2":
                                        System.out.println("Enter directory code: ");
                                        String codeSearch = scnr.nextLine();
                                        if (directoryCodes.containsKey(codeSearch)) {
                                                Resident pick = directoryCodes.get(codeSearch);
                                                System.out.println("Calling Apt: " + pick.getAptNumber());
                                        } else {
                                                System.out.println("Directory code not found");
                                        }
                                        break;
                                case "3":
                                        System.out.println("Calling front desk...");
                                        break;
                                // Case 4: Print "Thank you for visiting."
                                case "4":
                                        System.out.println("Thank you for visiting.");
                                        running = false;
                                        break;
                                case "5":
                                        System.out.println("1. Register.");
                                        System.out.println("2. Remove Resident");
                                        System.out.println("3. View All Residents");
                                        System.out.println("4. Return to Main Menu");
                                        System.out.println("Admin Request: ");

                                        String adminChoice = scnr.nextLine();
                                        switch (adminChoice) {
                                                case "1":
                                                        System.out.println("Register resident selected.");
                                                        break;
                                                case "2":
                                                        System.out.println("Remove resident selected.");
                                                        break;
                                                case "3":
                                                        System.out.println("View residents selected.");
                                                        break;
                                                case "4":
                                                        System.out.println("Returning to main menu.");
                                                        break;
                                                default:
                                                        System.out.println("Invalid option");
                                                        break;
                                        }
                                        // Default: Print "Invalid option."
                                default:
                                        System.out.println("Invalid option");
                        }
                }
                // Close Scanner
                // 8. Close the Scanner
                scnr.close();

        }
}