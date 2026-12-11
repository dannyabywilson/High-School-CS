import java.util.Arrays;
import java.util.Scanner;

/**
 * An interactive menu program that lets you try every method in MyMethods.
 * Pick a number from the menu, enter the inputs when asked, and the result is printed.
 *
 * @author Your Name
 * @version 1.0
 */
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
                runChoice(choice);
            }
        } catch (java.util.NoSuchElementException e) {
            // input ended (e.g. piped input); just exit quietly
        }
        System.out.println("Goodbye!");
    }

    private static void printMenu() {
        System.out.println();
        System.out.println(" 1. average (int array)         12. palindromeChecker");
        System.out.println(" 2. average (double array)      13. percentFinder");
        System.out.println(" 3. reverse                     14. areaSquare");
        System.out.println(" 4. factorial                   15. areaCircle");
        System.out.println(" 5. interest                    16. areaTriangle");
        System.out.println(" 6. readArrayFromFile           17. circumferenceCircle");
        System.out.println(" 7. writeArrayFile              18. rootChecker");
        System.out.println(" 8. sortAscending (ints)        19. afterTax");
        System.out.println(" 9. sortDescending (ints)       20. dotProduct");
        System.out.println("10. sortAscending (Strings)     21. roots");
        System.out.println("11. sortDescending (Strings)     0. Exit");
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
                System.out.println(f == -1 ? "Invalid input (must be 0 to 12)." : "Factorial: " + f);
                break;
            case 5:
                double pv = readDouble("Present value: ");
                double rate = readDouble("Rate per period as a decimal (0.05 = 5%): ");
                int n = readInt("Number of periods: ");
                System.out.printf("Future value: %.2f%n", MyMethods.interest(pv, rate, n));
                break;
            case 6:
                String[] lines = MyMethods.readArrayFromFile(readLine("File name: "));
                System.out.println("Read " + lines.length + " line(s):");
                for (int i = 0; i < lines.length; i++) {
                    System.out.println("  " + lines[i]);
                }
                break;
            case 7:
                String fileName = readLine("File name to write: ");
                String[] data = readStringArray();
                int num = readInt("How many elements to write (from index 0)? ");
                MyMethods.writeArrayFile(fileName, data, num);
                System.out.println("Done. Check " + fileName);
                break;
            case 8:
                int[] a1 = readIntArray();
                MyMethods.sortAscending(a1);
                System.out.println("Sorted: " + Arrays.toString(a1));
                break;
            case 9:
                int[] a2 = readIntArray();
                MyMethods.sortDescending(a2);
                System.out.println("Sorted: " + Arrays.toString(a2));
                break;
            case 10:
                String[] s1 = readStringArray();
                MyMethods.sortAscending(s1);
                System.out.println("Sorted: " + Arrays.toString(s1));
                break;
            case 11:
                String[] s2 = readStringArray();
                MyMethods.sortDescending(s2);
                System.out.println("Sorted: " + Arrays.toString(s2));
                break;
            case 12:
                String text = readLine("Text: ");
                System.out.println(MyMethods.palindromeChecker(text)
                        ? "Yes, it is a palindrome." : "No, it is not a palindrome.");
                break;
            case 13:
                double amount = readDouble("Amount: ");
                double percent = readDouble("Percent (15 = 15%): ");
                System.out.println("Result: " + MyMethods.percentFinder(amount, percent));
                break;
            case 14:
                System.out.println("Area: " + MyMethods.areaSquare(readDouble("Side length: ")));
                break;
            case 15:
                System.out.println("Area: " + MyMethods.areaCircle(readDouble("Radius: ")));
                break;
            case 16:
                double base = readDouble("Base: ");
                double height = readDouble("Height: ");
                System.out.println("Area: " + MyMethods.areaTriangle(base, height));
                break;
            case 17:
                System.out.println("Circumference: "
                        + MyMethods.circumferenceCircle(readDouble("Radius: ")));
                break;
            case 18:
                double[] c1 = readQuadratic();
                System.out.println("Number of real roots: "
                        + MyMethods.rootChecker(c1[0], c1[1], c1[2]));
                break;
            case 19:
                double price = readDouble("Price: ");
                double tax = readDouble("Tax percent (13 = 13%): ");
                System.out.printf("Total after tax: %.2f%n", MyMethods.afterTax(price, tax));
                break;
            case 20:
                System.out.println("First vector:");
                double x1 = readDouble("  x: ");
                double y1 = readDouble("  y: ");
                double z1 = readDouble("  z: ");
                System.out.println("Second vector:");
                double x2 = readDouble("  x: ");
                double y2 = readDouble("  y: ");
                double z2 = readDouble("  z: ");
                System.out.println("Dot product: " + MyMethods.dotProduct(x1, y1, z1, x2, y2, z2));
                break;
            case 21:
                double[] c2 = readQuadratic();
                double[] r = MyMethods.roots(c2[0], c2[1], c2[2]);
                if (r == null) {
                    System.out.println("No real roots.");
                } else {
                    System.out.println("Root(s): " + Arrays.toString(r));
                }
                break;
            default:
                System.out.println("Please choose a number from 0 to 21.");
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

    /**
     * Prompts for a list of words separated by spaces.
     *
     * @return the words entered
     */
    private static String[] readStringArray() {
        return readLine("Words separated by spaces: ").trim().split("\\s+");
    }

    /**
     * Prompts for the three coefficients of a quadratic equation.
     *
     * @return an array {A, B, C}
     */
    private static double[] readQuadratic() {
        System.out.println("For Ax^2 + Bx + C = 0:");
        double a = readDouble("  A: ");
        double b = readDouble("  B: ");
        double c = readDouble("  C: ");
        return new double[] { a, b, c };
    }
}
