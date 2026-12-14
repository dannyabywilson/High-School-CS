import java.util.Random;

/**
 * BinarySearch.java
 * Sorts an array of 1500 random integers (0-2500) with a bubble sort, then
 * performs 50 binary searches and reports the worst search and the average
 * number of comparisons.
 */
public class BinarySearch {

    public static void main(String[] args) {
        Random rand = new Random();

        final int arraySize = 1500;
        final int numSearches = 50;

        // Setup: fill the array with random numbers from 0-2500 inclusive
        int[] numbers = new int[arraySize];
        for (int i = 0; i < arraySize; i++) {
            numbers[i] = rand.nextInt(2501);
        }

        // Part 1: bubble sort into ascending order
        for (int pass = 0; pass < arraySize - 1; pass++) {
            for (int i = 0; i < arraySize - 1 - pass; i++) {
                if (numbers[i] > numbers[i + 1]) {
                    int temp = numbers[i];
                    numbers[i] = numbers[i + 1];
                    numbers[i + 1] = temp;
                }
            }
        }

        // Part 2: 50 binary searches
        int[] targets = new int[numSearches];
        int[] comparisons = new int[numSearches];

        for (int s = 0; s < numSearches; s++) {
            // Generate a target that has not been used in an earlier search
            int target;
            boolean repeat;
            do {
                target = rand.nextInt(2501);
                repeat = false;
                for (int p = 0; p < s; p++) {
                    if (targets[p] == target) {
                        repeat = true;
                    }
                }
            } while (repeat);
            targets[s] = target;

            // Binary search: count each time through the loop
            int low = 0;
            int high = arraySize - 1;
            int count = 0;
            while (low <= high) {
                count++;
                int mid = (low + high) / 2;
                if (numbers[mid] == target) {
                    break; // found it
                } else if (numbers[mid] < target) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }
            comparisons[s] = count;
        }

        // Find the worst search and the total number of comparisons
        int worstIndex = 0;
        int total = 0;
        for (int s = 0; s < numSearches; s++) {
            total += comparisons[s];
            if (comparisons[s] > comparisons[worstIndex]) {
                worstIndex = s;
            }
        }

        System.out.println("Binary Search Results");
        System.out.println("Worst search: search #" + (worstIndex + 1) + " for the number "
                + targets[worstIndex] + " took " + comparisons[worstIndex] + " comparisons.");
        System.out.println("Average comparisons: " + (double) total / numSearches);
    }
}
