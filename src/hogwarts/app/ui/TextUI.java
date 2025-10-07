package hogwarts.app.ui;

import java.util.ArrayList;
import java.util.Scanner;

public class TextUI
{
    // Scanner object to read user input from the console
    private Scanner scan = new Scanner(System.in);

    // Displays a numbered menu and prompts the user to choose an option.
    // menuOptions List of menu option strings to display
    public int promptInt(ArrayList<String> menuOptions)
    {
        int choice = -1; // Store user's choice (starts as invalid)

        // Keep asking until the user enters a valid number between 1 and menuOptions.size()
        while (choice < 1 || choice > menuOptions.size())
        {
            // Show the menu options, starting from 1
            for (int i = 0; i < menuOptions.size(); i++)
            {
                // Display index + 1 to make it user-friendly (1-based)
                System.out.println((i + 1) + ") " + menuOptions.get(i));
            }

            // Prompt the user to enter a number between 1 and the number of options
            System.out.print("Enter choice (1-" + menuOptions.size() + "): ");
            String input = scan.nextLine();

            try
            {
                // Try to convert the input to an integer
                choice = Integer.parseInt(input);

                // If the number is outside the valid range, show an error and retry
                if (choice < 1 || choice > menuOptions.size())
                {
                    System.out.println("Invalid choice, try again.");
                }
            }
            catch (NumberFormatException e)
            {
                // If input isn't a valid number (e.g. "abc"), show an error
                System.out.println("Invalid input, enter a number.");
            }
        }

        // Return the number the user entered
        return choice;
    }

    // Prompts the user for a line of text and returns it.
    public String promptString()
    {
        return scan.nextLine();
    }

    // Prompts the user to enter a non-negative integer.
    // Repeats the prompt until a valid number is entered.
    public int promptInt()
    {
        int num = -1;

        while (num < 0)
        {
            System.out.print("Enter a number: ");
            String input = scan.nextLine();

            try
            {
                // Try converting the input to an integer
                num = Integer.parseInt(input);

                // Check if the number is non-negative
                if (num < 0) {
                    System.out.println("Please enter a non-negative number.");
                }
            }
            catch (NumberFormatException e)
            {
                // If input wasn't a valid number
                System.out.println("Invalid input, enter a number.");
            }
        }

        return num; // Return the valid number
    }

    public int promptMenu(String menuHeading, ArrayList<String> menuOptions)
    {
        return 0; // Not implemented yet
    }
}

