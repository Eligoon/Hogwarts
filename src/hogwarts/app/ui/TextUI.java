package hogwarts.app.ui;

import java.util.ArrayList;
import java.util.Scanner;

public class TextUI
{
    private Scanner scan = new Scanner(System.in);

    public int promptInt(ArrayList<String> menuOptions)
    {
        int choice = -1;
        while (choice < 0)
        {
            for (int i = 0; i < menuOptions.size(); i++)
            {
                System.out.println(i + ") " + menuOptions.get(i));
            }
            System.out.print("Enter choice: ");
            String input = scan.nextLine();
            try
            {
                choice = Integer.parseInt(input);
                if (choice < 0 || choice >= menuOptions.size())
                {
                    System.out.println("Invalid choice, try again.");
                    choice = -1;
                }
            } catch (NumberFormatException e)
            {
                System.out.println("Invalid input, enter a number.");
            }
        }
        return choice;
    }


    public String promptString()
    {
        return scan.nextLine();
    }


    public int promptInt()
    {
        int num = -1;
        while (num < 0)
        {
            System.out.print("Enter a number: ");
            String input = scan.nextLine();
            try {
                num = Integer.parseInt(input);
                if (num < 0) {
                    System.out.println("Please enter a non-negative number.");
                }
            } catch (NumberFormatException e)
            {
                System.out.println("Invalid input, enter a number.");
            }
        }
        return num;
    }
}
