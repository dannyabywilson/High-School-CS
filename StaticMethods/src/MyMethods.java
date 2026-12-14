/**
 * MyMethods is a collection of reusable static helper methods
 * (math, geometry, string and finance utilities) that can be
 * used in later assignments and projects.
 *
 * @author  Daniel Wilson
 * @version 1.0
 */
public class MyMethods {

    /**
     * Calculates the integer average of the integers in an array.
     * Uses integer division, so any fractional part is discarded.
     *
     * @param a an array of integers (must not be null or empty)
     * @return an integer representing the average of the contents of the array
     * @throws IllegalArgumentException if a is null or empty
     */
    public static int average(int[] a) {
        if (a == null || a.length == 0) {
            throw new IllegalArgumentException("Array must contain at least one element");
        }
        long sum = 0; // long avoids overflow when summing large ints
        for (int i = 0; i < a.length; i++) {
            sum += a[i];
        }
        return (int) (sum / a.length);
    }

    /**
     * Calculates the average of the double values in an array.
     *
     * @param a an array of doubles (must not be null or empty)
     * @return a double representing the average of the contents of the array
     * @throws IllegalArgumentException if a is null or empty
     */
    public static double average(double[] a) {
        if (a == null || a.length == 0) {
            throw new IllegalArgumentException("Array must contain at least one element");
        }
        double sum = 0;
        for (int i = 0; i < a.length; i++) {
            sum += a[i];
        }
        return sum / a.length;
    }

    /**
     * Reverses the characters of a string.
     *
     * @param s a string to be reversed
     * @return a string that is the reverse of s
     */
    public static String reverse(String s) {
        String result = "";
        for (int i = s.length() - 1; i >= 0; i--) {
            result += s.charAt(i);
        }
        return result;
    }

    /**
     * Calculates the factorial of a non-negative integer.
     * The result fits in an int only for values 0 through 12.
     *
     * @param i an integer (0 to 12) to have its factorial calculated
     * @return an integer representing the factorial of i
     * @throws IllegalArgumentException if i is negative or greater than 12
     */
    public static int factorial(int i) {
        if (i < 0 || i > 12) {
            throw new IllegalArgumentException("i must be between 0 and 12 inclusive");
        }
        int result = 1;
        for (int k = 2; k <= i; k++) {
            result *= k;
        }
        return result;
    }

    /**
     * Calculates the future value of a present value with compound interest,
     * using FV = PV * (1 + i)^n.
     *
     * @param PV the present value amount on which interest is calculated
     * @param i  the interest rate per period as a decimal (e.g. 0.05 for 5%)
     * @param n  the number of interest compounding periods
     * @return a double representing the future amount after interest is applied
     */
    public static double interest(double PV, double i, int n) {
        return PV*Math.pow(1+i, n);
    }

    /**
     * Determines whether a string is a palindrome. Case, spaces and
     * punctuation are ignored, so "A man, a plan, a canal: Panama" is a palindrome.
     *
     * @param s a String to be checked for palindrome status
     * @return true if s is a palindrome, false otherwise
     */
    public static boolean palindromeChecker(String s) {
        // Build a cleaned version containing only lowercase letters and digits
        String cleaned = "";
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isLetterOrDigit(c)) {
                cleaned += Character.toLowerCase(c);
            }
        }
        // Compare characters from both ends moving inward
        int left = 0;
        int right = cleaned.length() - 1;
        while (left < right) {
            if (cleaned.charAt(left) != cleaned.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    /**
     * Calculates a percentage of an amount.
     *
     * @param amount  the initial amount
     * @param percent the percent of amount to be calculated (e.g. 15 for 15%)
     * @return a double representing the calculated percent of amount
     */
    public static double percentFinder(double amount, double percent) {
        return amount*(percent/100);
    }

    /**
     * Calculates the area of a square.
     *
     * @param length a double representing the length of the side of the square
     * @return a double representing the area of the square
     */
    public static double areaSquare(double length) {
        return length*length;
    }

    /**
     * Calculates the area of a circle.
     *
     * @param radius a double representing the radius of the circle
     * @return a double representing the area of a circle with the specified radius
     */
    public static double areaCircle(double radius) {
        return Math.PI*radius*radius;
    }

    /**
     * Calculates the area of a triangle.
     *
     * @param base   a double representing the base of the triangle
     * @param height a double representing the height of the triangle
     * @return a double representing the area of the triangle
     */
    public static double areaTriangle(double base, double height) {
        return 0.5*base*height;
    }

    /**
     * Calculates the circumference of a circle.
     *
     * @param radius a double representing the radius of the circle
     * @return a double representing the circumference of a circle with the specified radius
     */
    public static double circumferenceCircle(double radius) {
        return 2*Math.PI*radius;
    }

    /**
     * Calculates the total price of an item after tax is applied.
     * Reuses {@link #percentFinder(double, double)} to compute the tax amount.
     *
     * @param price a double representing the price of the item
     * @param tax   a double representing the tax rate as a percent (e.g. 13 for 13% HST)
     * @return a double representing the total price of the item after tax
     */
    public static double afterTax(double price, double tax) {
        return price+(price*(tax/100));
    }
}
