package util;

import java.util.Scanner;

public class InputUtil {

    private static Scanner sc = new Scanner(System.in);

    // Read normal String
    public static String readString(String message) {

        while (true) {

            System.out.print(message);

            String input = sc.nextLine().trim();

            if (!input.isEmpty()) {
                return input;
            }

            System.out.println("Input cannot be empty. Please try again.");
        }
    }

    // Read age
    public static int readAge(String message) {

        while (true) {

            try {

                System.out.print(message);

                int age = Integer.parseInt(sc.nextLine());

                if (age >= 1 && age <= 100) {
                    return age;
                }

                System.out.println("Age must be between 1 and 100.");

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid number.");
            }
        }
    }

    // Read year
    public static int readYear(String message) {

        while (true) {

            try {

                System.out.print(message);

                int year = Integer.parseInt(sc.nextLine());

                if (year >= 1 && year <= 4) {
                    return year;
                }

                System.out.println("Year must be between 1 and 4.");

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid number.");
            }
        }
    }

    // Read gender
    public static String readGender(String message) {

        while (true) {

            System.out.print(message);

            String gender = sc.nextLine().trim();

            if (gender.equalsIgnoreCase("Male")) {
                return "Male";
            }

            if (gender.equalsIgnoreCase("Female")) {
                return "Female";
            }

            if (gender.equalsIgnoreCase("Other")) {
                return "Other";
            }

            System.out.println(
                    "Please enter Male, Female, or Other.");
        }
    }

    // Read marks
    public static double readMarks(String message) {

        while (true) {

            try {

                System.out.print(message);

                double marks = Double.parseDouble(sc.nextLine());

                if (marks >= 0 && marks <= 100) {
                    return marks;
                }

                System.out.println(
                        "Marks must be between 0 and 100.");

            } catch (NumberFormatException e) {

                System.out.println(
                        "Please enter a valid number.");
            }
        }
    }

    // Read integer
    public static int readInt(String message) {

        while (true) {

            try {

                System.out.print(message);

                return Integer.parseInt(sc.nextLine());

            } catch (NumberFormatException e) {

                System.out.println(
                        "Please enter a valid number.");
            }
        }
    }

    // Read double
    public static double readDouble(String message) {

        while (true) {

            try {

                System.out.print(message);

                return Double.parseDouble(sc.nextLine());

            } catch (NumberFormatException e) {

                System.out.println(
                        "Please enter a valid number.");
            }
        }
    }
}