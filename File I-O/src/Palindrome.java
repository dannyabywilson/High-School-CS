/*
Name: Daniel
Date: Friday December 11
Title: Palindrome
Description: This program reads a list of words from a text file and determines which ones are palindromes.
 */
import java.io.*;

//REMEMBER: You must have a file called wordList.txt in the largest directory for it to work.

public class Palindrome {

    public static void main(String[] args) throws Exception {
        File file = new File("pwordList.txt");

        // first pass: count the lines so the arrays can be the right size
        BufferedReader reader = new BufferedReader(new FileReader(file));
        int lines = 0;
        while (reader.readLine() != null) {
            lines++;
        }
        reader.close();

        String[] palindromes = new String[lines];
        String[] nonPalindromes = new String[lines];
        int palindromeCount = 0;
        int nonPalindromeCount = 0;

        // second pass: sort each word into the correct array
        reader = new BufferedReader(new FileReader(file));
        String text = null;
        while ((text = reader.readLine()) != null) {
            text = text.trim();

            // skip blank lines
            if (text.length() > 0) {
                // reverse the word and compare it to the original
                String reversed = new StringBuilder(text).reverse().toString();

                if (text.equalsIgnoreCase(reversed)) {
                    palindromes[palindromeCount] = text;
                    palindromeCount++;
                } else {
                    nonPalindromes[nonPalindromeCount] = text;
                    nonPalindromeCount++;
                }
            }
        }
        reader.close();

        System.out.println("Number of palindromes: " + palindromeCount);
        System.out.println("Number of non-palindromes: " + nonPalindromeCount);

        // write the palindromes to their file
        PrintWriter palindromeOut = new PrintWriter(new FileOutputStream("palindromeList.txt"));
        for (int i = 0; i < palindromeCount; i++) {
            palindromeOut.println(palindromes[i]);
        }
        palindromeOut.close();

        // write the non-palindromes to their file
        PrintWriter nonPalindromeOut = new PrintWriter(new FileOutputStream("nonpalindromeList.txt"));
        for (int i = 0; i < nonPalindromeCount; i++) {
            nonPalindromeOut.println(nonPalindromes[i]);
        }
        nonPalindromeOut.close();
    }
}