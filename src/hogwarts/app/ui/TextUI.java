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
        int choice = -1; // Store the user's choice (initialized as invalid)

        while (choice < 0)
        {
            // Print each menu option with an index (starting from 0)
            for (int i = 0; i < menuOptions.size(); i++)
            {
                System.out.println(i + ") " + menuOptions.get(i));
            }

            // Prompt user for input
            System.out.print("Enter choice: ");
            String input = scan.nextLine();

            try
            {
                // Try converting the input to an integer
                choice = Integer.parseInt(input);

                // Validate that the choice is within the valid range
                if (choice < 0 || choice >= menuOptions.size())
                {
                    System.out.println("Invalid choice, try again.");
                    choice = -1; // Reset to invalid if out of bounds
                }
            }
            catch (NumberFormatException e)
            {
                // If input wasn't a valid number
                System.out.println("Invalid input, enter a number.");
            }
        }

        return choice; // Return the valid user choice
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

