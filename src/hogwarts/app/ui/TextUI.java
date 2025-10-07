package hogwarts.app.ui;

import java.util.ArrayList;
import java.util.Scanner;

public class TextUI
{
    // Scanner object to read user input from the console
    private Scanner scan = new Scanner(System.in);

    // Displays a numbered menu and optionally includes a "0) Exit" option.
    // Prompts the user to select one of the options by entering a number.
    // Returns the selected option number (0 if "Exit program" is chosen, and it's enabled).
    public int promptMenuOptions(ArrayList<String> menuOptions, boolean includeExitOption)
    {
        int choice = -1; // Stores the user's input. Initialized to an invalid value to enter the loop.

        // Determine the minimum valid choice number.
        // If includeExitOption is true, user can enter 0 (for Exit); otherwise, minimum is 1.
        int minChoice = includeExitOption ? 0 : 1;

        // Repeat the prompt until a valid number within the allowed range is entered
        while (choice < minChoice || choice > menuOptions.size())
        {
            // If Exit is allowed, show the "0) Exit" option
            if (includeExitOption)
            {
                System.out.println("0) Exit program");
            }

            // Display the menu options starting from 1 (user-friendly numbering)
            for (int i = 0; i < menuOptions.size(); i++)
            {
                System.out.println((i + 1) + ") " + menuOptions.get(i));
            }

            // Prompt the user to enter a choice
            System.out.print("Enter choice: ");
            String input = scan.nextLine(); // Read user input as a string

            try
            {
                // Try to parse the input into an integer
                choice = Integer.parseInt(input);

                // Check if the choice is outside the allowed range
                if (choice < minChoice || choice > menuOptions.size())
                {
                    System.err.println("Invalid choice, try again.");
                }
            }
            catch (NumberFormatException e)
            {
                // If the input wasn't a valid integer (e.g., letters or symbols), show an error
                System.err.println("Invalid input, enter a number.");
            }
        }

        // Return the user's valid choice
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
                    System.err.println("Please enter a non-negative number.");
                }
            }
            catch (NumberFormatException e)
            {
                // If input wasn't a valid number
                System.err.println("Invalid input, enter a valid number.");
            }
        }

        return num; // Return the valid number
    }

    public int promptMenu(String menuHeading, ArrayList<String> menuOptions, boolean endWithZero)
    {
        // Show the menu header
        System.out.println("""
                    Student Menu
                    ------------
                    """);

        return promptMenuOptions(menuOptions, true);
    }
}

