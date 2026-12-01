import java.util.Scanner;

public class SafeInput {

    public static String getNonZeroLenString(
            Scanner console,
            String prompt) {

        String input;

        do {

            System.out.print(prompt);

            input = console.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("Input cannot be empty.");
            }

        } while (input.isEmpty());

        return input;
    }

    public static String getRegExString(
            Scanner console,
            String prompt,
            String pattern) {

        String input;

        do {

            System.out.print(prompt);

            input = console.nextLine();

            if (!input.matches(pattern)) {
                System.out.println("Invalid input. Try again.");
            }

        } while (!input.matches(pattern));

        return input;
    }

    public static int getRangedInt(
            Scanner console,
            String prompt,
            int low,
            int high) {

        while (true) {

            System.out.print(prompt);

            if (console.hasNextInt()) {

                int value = console.nextInt();

                console.nextLine();

                if (value >= low && value <= high) {
                    return value;
                }

                System.out.println(
                        "Enter a number between " + low + " and " + high
                );

            } else {

                String trash = console.nextLine();

                System.out.println("Invalid input: " + trash);
            }
        }
    }

    public static boolean getYNConfirm(
            Scanner console,
            String prompt) {

        while (true) {

            System.out.print(prompt + " (Y/N): ");

            String input = console.nextLine().trim();

            if (input.equalsIgnoreCase("Y")) {
                return true;
            }

            if (input.equalsIgnoreCase("N")) {
                return false;
            }

            System.out.println("Please enter Y or N.");
        }
    }
}