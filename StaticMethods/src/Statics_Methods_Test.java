import java.util.NoSuchElementException;
import java.util.Scanner;

public class Statics_Methods_Test {

    private static Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== MyMethods Demo ===");
        try {
            int choice = -1;
            while (choice != 0) {
                printMenu();
                choice = readInt("Choice: ");
                System.out.println();
                try {
                    runChoice(choice);
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
        } catch (NoSuchElementException e) {
        }
        System.out.println("Goodbye!");
    }

    private static void printMenu() {
        System.out.println();
        System.out.println(" 1. average (int array)         7. percentFinder");
        System.out.println(" 2. average (double array)      8. areaSquare");
        System.out.println(" 3. reverse                     9. areaCircle");
        System.out.println(" 4. factorial                  10. areaTriangle");
        System.out.println(" 5. interest                   11. circumferenceCircle");
        System.out.println(" 6. palindromeChecker          12. afterTax");
        System.out.println(" 0. Exit");
    }

    private static void runChoice(int choice) {
        switch (choice) {
            case 0:
                break;
            case 1:
                int[] ints = readIntArray();
                System.out.println("Average: " + MyMethods.average(ints));
                break;
            case 2:
                double[] doubles = readDoubleArray();
                System.out.println("Average: " + MyMethods.average(doubles));
                break;
            case 3:
                System.out.println("Reversed: " + MyMethods.reverse(readLine("Text: ")));
                break;
            case 4:
                int f = MyMethods.factorial(readInt("Number (0-12): "));
                System.out.println("Factorial: " + f);
                break;
            case 5:
                double pv = readDouble("Present value: ");
                double rate = readDouble("Rate per period as a decimal (0.05 = 5%): ");
                int n = readInt("Number of periods: ");
                System.out.printf("Future value: %.2f%n", MyMethods.interest(pv, rate, n));
                break;
            case 6:
                String text = readLine("Text: ");
                System.out.println(MyMethods.palindromeChecker(text)
                        ? "Yes, it is a palindrome." : "No, it is not a palindrome.");
                break;
            case 7:
                double amount = readDouble("Amount: ");
                double percent = readDouble("Percent (15 = 15%): ");
                System.out.println("Result: " + MyMethods.percentFinder(amount, percent));
                break;
            case 8:
                System.out.println("Area: " + MyMethods.areaSquare(readDouble("Side length: ")));
                break;
            case 9:
                System.out.println("Area: " + MyMethods.areaCircle(readDouble("Radius: ")));
                break;
            case 10:
                double base = readDouble("Base: ");
                double height = readDouble("Height: ");
                System.out.println("Area: " + MyMethods.areaTriangle(base, height));
                break;
            case 11:
                System.out.println("Circumference: "
                        + MyMethods.circumferenceCircle(readDouble("Radius: ")));
                break;
            case 12:
                double price = readDouble("Price: ");
                double tax = readDouble("Tax percent (13 = 13%): ");
                System.out.printf("Total after tax: %.2f%n", MyMethods.afterTax(price, tax));
                break;
            default:
                System.out.println("Please choose a number from 0 to 12.");
        }
    }

    private static String readLine(String prompt) {
        System.out.print(prompt);
        return in.nextLine();
    }

    private static int readInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(readLine(prompt).trim());
            } catch (NumberFormatException e) {
                System.out.println("That's not a whole number. Try again.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            try {
                return Double.parseDouble(readLine(prompt).trim());
            } catch (NumberFormatException e) {
                System.out.println("That's not a number. Try again.");
            }
        }
    }

    private static int[] readIntArray() {
        while (true) {
            try {
                String[] parts = readLine("Integers separated by spaces: ").trim().split("\\s+");
                int[] result = new int[parts.length];
                for (int i = 0; i < parts.length; i++) {
                    result[i] = Integer.parseInt(parts[i]);
                }
                return result;
            } catch (NumberFormatException e) {
                System.out.println("Please enter whole numbers only. Try again.");
            }
        }
    }

    private static double[] readDoubleArray() {
        while (true) {
            try {
                String[] parts = readLine("Numbers separated by spaces: ").trim().split("\\s+");
                double[] result = new double[parts.length];
                for (int i = 0; i < parts.length; i++) {
                    result[i] = Double.parseDouble(parts[i]);
                }
                return result;
            } catch (NumberFormatException e) {
                System.out.println("Please enter numbers only. Try again.");
            }
        }
    }
}