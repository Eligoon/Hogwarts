package hogwarts.app.ui;

import java.util.ArrayList;
import java.util.Scanner;

public class TextUI
{
    // Scanner object to read user input from the console
    private Scanner scan = new Scanner(System.in);

    // Displays a numbered menu and prompts the user to select one of the options.
    // The menu can optionally place the "Exit" option as the last item, numbered 0.
    // If true, the last menu option is displayed as "0) Option".
    // If false, options are numbered from 1 and up.
    public int promptMenuOptions(ArrayList<String> menuOptions, boolean endWithZero)
    {
        int choice = -1; // Initialize with an invalid value to ensure the loop runs at least once

        // Repeat until the user enters a valid choice
        while (true)
        {
            // Print the menu options
            for (int i = 0; i < menuOptions.size(); i++)
            {
                // Check if this is the last option AND we want it to appear as 0
                if (endWithZero && i == menuOptions.size() - 1)
                {
                    // Print a blank line before the final option to separate it visually
                    System.out.println();
                    System.out.println("0) " + menuOptions.get(i)); // Number it as 0
                }
                else
                {
                    // Otherwise, print normally, starting from 1
                    System.out.println((i + 1) + ") " + menuOptions.get(i));
                }
            }

            // Ask the user for input
            System.out.print("Enter choice: ");
            String input = scan.nextLine(); // Read input as string to safely handle invalid inputs

            try
            {
                // Try converting the input to an integer
                choice = Integer.parseInt(input);

                // Validate the input based on endWithZero setting
                if (endWithZero)
                {
                    // If the last option is numbered 0, valid choices are from 0 to menuOptions.size() - 1
                    if (choice >= 0 && choice < menuOptions.size())
                    {
                        return choice; // Valid choice; return it
                    }
                }
                else
                {
                    // Otherwise, valid choices are from 1 to menuOptions.size()
                    if (choice >= 1 && choice <= menuOptions.size())
                    {
                        return choice; // Valid choice; return it
                    }
                }

                // If we reach here, the number was outside the valid range
                System.err.println("Invalid choice, try again.");
            }
            catch (NumberFormatException e)
            {
                // Handle the case where input wasn't a valid number (e.g. letters)
                System.err.println("Invalid input, enter a number.");
            }
        }
    }

    // Prompts the user for a line of text with a message and returns it.
    public String promptString(String msg)
    {
        System.out.println(msg);
        return scan.nextLine();
    }

    // Prompts the user to enter a non-negative integer with a custom message.
    // Repeats the prompt until a valid number is entered.
    public int promptInt(String msg)
    {
        int num = -1;

        while (num < 0)
        {
            System.out.print(msg + " ");
            String input = scan.nextLine();

            try
            {
                // Try converting the input to an integer
                num = Integer.parseInt(input);

                // Check if the number is non-negative
                if (num < 0)
                {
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

    // Displays a menu with a heading and lets the user make a selection.
    // Uses promptMenuOptions to handle user input.
    public int promptMenu(String menuHeading, ArrayList<String> menuOptions, boolean endWithZero)
    {
        // Show the menu header
        System.out.println(menuHeading +
                """
                \n
                ------------
                """);

        return promptMenuOptions(menuOptions, endWithZero);
    }

    public String promptString(String msg, String defaultValue)
    {
        System.out.print(msg + " (" + defaultValue + "): ");
        String input = scan.nextLine().trim();

        if (input.isEmpty())
        {
            return defaultValue;
        }
        else
        {
           return input;
        }
    }

    public int promptInt(String msg, int defaultValue)
    {
        System.out.print(msg + " (" + defaultValue + "): ");
        String input = scan.nextLine().trim();

        if (input.isEmpty())
        {
            return defaultValue;
        }
        else
        {
            return Integer.parseInt(input);
        }
    }
}
