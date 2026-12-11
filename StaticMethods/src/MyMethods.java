import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;

public class MyMethods {


    public static int average(int[] a) {
        if (a == null || a.length == 0) {
            return 0;
        }
        long sum = 0; // long avoids overflow with large values
        for (int i = 0; i < a.length; i++) {
            sum += a[i];
        }
        return (int) (sum / a.length);
    }


    public static double average(double[] a) {
        if (a == null || a.length == 0) {
            return 0;
        }
        double sum = 0;
        for (int i = 0; i < a.length; i++) {
            sum += a[i];
        }
        return sum / a.length;
    }


    public static String reverse(String s) {
        if (s == null) {
            return null;
        }
        String result = "";
        for (int i = s.length() - 1; i >= 0; i--) {
            result += s.charAt(i);
        }
        return result;
    }


    public static int factorial(int i) {
        if (i < 0 || i > 12) {
            return -1;
        }
        int result = 1;
        for (int k = 2; k <= i; k++) {
            result *= k;
        }
        return result;
    }


    public static double interest(double PV, double i, int n) {
        return PV * Math.pow(1 + i, n);
    }

    public static String[] readArrayFromFile(String fileName) {
        String[] temp = new String[10000]; // arbitrarily large temporary array
        int count = 0;

        try (BufferedReader in = new BufferedReader(new FileReader(fileName))) {
            String line = in.readLine();
            while (line != null && count < temp.length) {
                temp[count] = line;
                count++;
                line = in.readLine();
            }
        } catch (IOException e) {
            System.out.println("Could not read file: " + fileName);
            return new String[0];
        }

        String[] result = new String[count];
        for (int i = 0; i < count; i++) {
            result[i] = temp[i];
        }
        return result;
    }

    public static void writeArrayFile(String fileName, String[] A, int num) {
        if (A == null) {
            return;
        }
        int limit = Math.min(num, A.length);
        try (PrintWriter out = new PrintWriter(fileName)) {
            for (int i = 0; i < limit; i++) {
                out.println(A[i]);
            }
        } catch (IOException e) {
            System.out.println("Could not write file: " + fileName);
        }
    }

    public static void sortAscending(int[] A) {
        for (int i = 0; i < A.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < A.length; j++) {
                if (A[j] < A[min]) {
                    min = j;
                }
            }
            int temp = A[i];
            A[i] = A[min];
            A[min] = temp;
        }
    }

    public static void sortDescending(int[] A) {
        for (int i = 0; i < A.length - 1; i++) {
            int max = i;
            for (int j = i + 1; j < A.length; j++) {
                if (A[j] > A[max]) {
                    max = j;
                }
            }
            int temp = A[i];
            A[i] = A[max];
            A[max] = temp;
        }
    }

    public static void sortAscending(String[] S) {
        for (int i = 0; i < S.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < S.length; j++) {
                if (S[j].compareToIgnoreCase(S[min]) < 0) {
                    min = j;
                }
            }
            String temp = S[i];
            S[i] = S[min];
            S[min] = temp;
        }
    }

    public static void sortDescending(String[] S) {
        for (int i = 0; i < S.length - 1; i++) {
            int max = i;
            for (int j = i + 1; j < S.length; j++) {
                if (S[j].compareToIgnoreCase(S[max]) > 0) {
                    max = j;
                }
            }
            String temp = S[i];
            S[i] = S[max];
            S[max] = temp;
        }
    }
    public static boolean palindromeChecker(String s) {
        if (s == null) {
            return false;
        }
        String cleaned = "";
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isLetterOrDigit(c)) {
                cleaned += Character.toLowerCase(c);
            }
        }
        return cleaned.equals(reverse(cleaned));
    }

    public static double percentFinder(double amount, double percent) {
        return amount * percent / 100.0;
    }

    public static double afterTax(double price, double tax) {
        return price + percentFinder(price, tax);
    }

    public static double areaSquare(double length) {
        return length * length;
    }

    public static double areaCircle(double radius) {
        return Math.PI * radius * radius;
    }


    public static double areaTriangle(double base, double height) {
        return 0.5 * base * height;
    }


    public static double circumferenceCircle(double radius) {
        return 2 * Math.PI * radius;
    }


    public static int rootChecker(double A, double B, double C) {
        if (A == 0) {
            return (B == 0) ? 0 : 1;
        }
        double discriminant = B * B - 4 * A * C;
        if (discriminant > 0) {
            return 2;
        } else if (discriminant == 0) {
            return 1;
        } else {
            return 0;
        }
    }


    public static double[] roots(double A, double B, double C) {
        int count = rootChecker(A, B, C);
        if (count == 0) {
            return null;
        }
        if (A == 0) {
            return new double[] { -C / B };
        }
        double discriminant = B * B - 4 * A * C;
        if (count == 1) {
            return new double[] { -B / (2 * A) };
        }
        double sqrt = Math.sqrt(discriminant);
        return new double[] { (-B + sqrt) / (2 * A), (-B - sqrt) / (2 * A) };
    }
    

    public static double dotProduct(double X1, double Y1, double Z1,
                                    double X2, double Y2, double Z2) {
        return X1 * X2 + Y1 * Y2 + Z1 * Z2;
    }
}