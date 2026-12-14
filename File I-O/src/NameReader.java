/*
Name: Daniel
Date: Friday December 11
Title: NameReader
Description: This program reads a list of names from a text file and allows the user to interact with the data.
 */
import java.io.*;
import java.util.Scanner;

//REMEMBER: You must have a file called wordList.txt in the largest directory for it to work.

public class NameReader {

    public static void main(String[] args) throws Exception {
        File file = new File("nameList.txt");

        // first pass: count the lines (3 lines per name) so the array is the right size
        BufferedReader reader = new BufferedReader(new FileReader(file));
        int lines = 0;
        while (reader.readLine() != null) {
            lines++;
        }
        reader.close();

        Name[] names = new Name[lines / 3];

        // second pass: read each name; a blank title line means no title
        reader = new BufferedReader(new FileReader(file));
        for (int i = 0; i < names.length; i++) {
            names[i] = new Name();
            names[i].title = reader.readLine().trim();
            names[i].firstName = reader.readLine().trim();
            names[i].lastName = reader.readLine().trim();
        }
        reader.close();

        Scanner keyboard = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("");
            System.out.println("1 - Display names and change a title");
            System.out.println("2 - Search for a first name");
            System.out.println("3 - Add a new name");
            System.out.println("4 - Exit");
            System.out.println("Enter your choice: ");
            String choice = keyboard.nextLine().trim();

            if (choice.equals("1")) {
                // display every name with its index number and initials
                System.out.println("index number     title     first name     last name     initials");
                for (int i = 0; i < names.length; i++) {
                    System.out.println(i + "                " + names[i].title + "       " + names[i].firstName + "            "
                            + names[i].lastName + "             " + names[i].firstName.substring(0, 1) + "."
                            + names[i].lastName.substring(0, 1) + ".");
                }

                System.out.println("Enter the index number of the name to change: ");
                String indexChoice = keyboard.nextLine().trim();

                boolean found = false;
                for (int i = 0; i < names.length; i++) {
                    if (indexChoice.equals("" + i)) { // compare the text typed to each index
                        System.out.println("Enter the new title (leave blank for no title): ");
                        String newTitle = keyboard.nextLine().trim();
                        names[i].title = names[i].setTitle(newTitle);
                        System.out.println("Title updated.");
                        found = true;
                    }
                }
                if (!found) {
                    System.out.println("That is not a valid index number.");
                }

            } else if (choice.equals("2")) {
                System.out.println("Enter a first name to search for: ");
                String search = keyboard.nextLine().trim();

                // count the matches first
                int matches = 0;
                for (int i = 0; i < names.length; i++) {
                    if (names[i].firstName.equalsIgnoreCase(search)) {
                        matches++;
                    }
                }
                System.out.println("Number of matching names: " + matches);

                // then list them
                for (int i = 0; i < names.length; i++) {
                    if (names[i].firstName.equalsIgnoreCase(search)) {
                        System.out.println(names[i].title + " " + names[i].firstName + " " + names[i].lastName);
                    }
                }

            } else if (choice.equals("3")) {
                // the Name methods prompt the user and store the answers
                Name newName = new Name();
                newName.getTitle();
                newName.getFirst();
                newName.getLast();

                if (newName.firstName.length() == 0 || newName.lastName.length() == 0) {
                    System.out.println("First and last names are required. No name was added.");
                } else {
                    // arrays cannot grow, so copy everything into a new array that is one bigger
                    Name[] bigger = new Name[names.length + 1];
                    for (int i = 0; i < names.length; i++) {
                        bigger[i] = names[i];
                    }
                    bigger[names.length] = newName;
                    names = bigger;
                    System.out.println("Name added.");
                }

            } else if (choice.equals("4")) {
                running = false;

            } else {
                System.out.println("Please enter a number from 1 to 4.");
            }
        }

        // before closing, write the updated names and the title/initials files
        FileOutputStream namesHandle = new FileOutputStream("updatedNames.txt");
        PrintWriter namesOut = new PrintWriter(namesHandle);
        FileOutputStream initialsHandle = new FileOutputStream("updatedInitials.txt");
        PrintWriter initialsOut = new PrintWriter(initialsHandle);

        for (int i = 0; i < names.length; i++) {
            namesOut.println(names[i].title); // blank line if there is no title
            namesOut.println(names[i].firstName);
            namesOut.println(names[i].lastName);

            initialsOut.println(names[i].title);
            initialsOut.println(names[i].firstName.substring(0, 1) + ". "
                    + names[i].lastName.substring(0, 1) + ".");
        }
        namesOut.close();
        initialsOut.close();

        System.out.println("updatedNames.txt and updatedInitials.txt have been written.");
    }
}