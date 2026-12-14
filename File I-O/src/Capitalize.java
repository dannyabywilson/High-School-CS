/*
Name: Daniel
Date: Friday December 11
Title: Capitalize
Description: This program reads a list of words from a text file, converts them to uppercase, and writes the uppercase words to a new text file.
 */
import java.io.*;

//REMEMBER: You must have a file called wordList.txt in the largest directory for it to work.
public class Capitalize {


    public static void main(String[] args) throws Exception {

        File file = new File("wordList.txt");


        // first pass: count the lines so the array can be the right size
        BufferedReader reader = new BufferedReader(new FileReader(file));
        int lines = 0;
        while (reader.readLine() != null) {
            lines++;
        }
        reader.close(); // close the file stream when finished

        String[] words = new String[lines];
        int count = 0;

        // second pass: read the words into the array, one line at a time
        reader = new BufferedReader(new FileReader(file));
        String text = null;
        while ((text = reader.readLine()) != null) {
            text = text.trim();
            if (text.length() > 0) { // skip blank lines
                words[count] = text;
                count++;
            }
        }
        reader.close();

        System.out.println("Number of words: " + count);

        // convert every word to uppercase
        for (int i = 0; i < count; i++) {
            words[i] = words[i].toUpperCase();
        }

        // write the uppercase words to the new file
        FileOutputStream fileHandle = new FileOutputStream("CapitalWordList.txt");
        PrintWriter fileOut = new PrintWriter(fileHandle);
        for (int i = 0; i < count; i++) {
            fileOut.println(words[i]);
        }
        fileOut.close();

        System.out.println("CapitalWordList.txt has been successfully written");

    }
}