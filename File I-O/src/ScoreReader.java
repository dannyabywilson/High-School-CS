/*
Name: Daniel
Date: Friday December 11
Title: ScoreReader
Description: This program reads scores from a text file and determines the highest and lowest performers.
 */
import java.io.*;
import java.util.Scanner;

//REMEMBER: You must have a file called wordList.txt in the largest directory for it to work.

public class ScoreReader {

    public static void main(String[] args) throws Exception {
        File file = new File("results.txt");
        Scanner input = new Scanner(file);

        int numJudges = 5;
        String highName = "";
        String lowName = "";
        double highTotal = 0;
        double lowTotal = 0;
        boolean firstEntry = true;

        // each entry is: name, event, then 5 scores (one per line)
        while (input.hasNextLine()) {
            String name = input.nextLine();
            if (name.trim().length() > 0) { // skip blank lines
                input.nextLine(); // the event is not needed, but must be read to skip it

                double total = 0;
                for (int i = 0; i < numJudges; i++) {
                    total = total + Double.parseDouble(input.nextLine());
                }

                // the first entry starts as both the highest and lowest
                if (firstEntry || total > highTotal) {
                    highTotal = total;
                    highName = name;
                }
                if (firstEntry || total < lowTotal) {
                    lowTotal = total;
                    lowName = name;
                }
                firstEntry = false;
            }
        }
        input.close();

        // round to 2 decimal places so the output is tidy
        double highAverage = highTotal / numJudges;
        double lowAverage = lowTotal / numJudges;
        highTotal = (int) (highTotal * 100 + 0.5) / 100.0;
        highAverage = (int) (highAverage * 100 + 0.5) / 100.0;
        lowTotal = (int) (lowTotal * 100 + 0.5) / 100.0;
        lowAverage = (int) (lowAverage * 100 + 0.5) / 100.0;

        System.out.println("Highest score: " + highName + ", total: " + highTotal
                + ", average: " + highAverage);
        System.out.println("Lowest score: " + lowName + ", total: " + lowTotal
                + ", average: " + lowAverage);
    }
}