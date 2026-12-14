import java.util.Random;

/**
 * LinearSearch.java
 * Performs 50 linear searches on an array of 1500 random integers (0-2500)
 * and reports the worst search and the average number of comparisons.
 */
public class LinearSearch {

    public static void main(String[] args) {
        Random rand = new Random();

        final int arraySize = 1500;
        final int numSearches = 50;

        // Setup: fill the array with random numbers from 0-2500 inclusive
        int[] numbers = new int[arraySize];
        for (int i = 0; i < arraySize; i++) {
            numbers[i] = rand.nextInt(2501);
        }

        int[] targets = new int[numSearches];   // the number searched for each time
        int[] comparisons = new int[numSearches]; // comparisons made in each search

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

            // Linear search: count each index that is compared
            int count = 0;
            for (int i = 0; i < arraySize; i++) {
                count++;
                if (numbers[i] == target) {
                    break; // found it, stop searching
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

        System.out.println("Linear Search Results");
        System.out.println("Worst search: search #" + (worstIndex + 1) + " for the number "
                + targets[worstIndex] + " took " + comparisons[worstIndex] + " comparisons.");
        System.out.println("Average comparisons: " + (double) total / numSearches);
    }
}