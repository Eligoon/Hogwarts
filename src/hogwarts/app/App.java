package hogwarts.app;

import hogwarts.app.ui.TextUI;
import hogwarts.data.House;
import hogwarts.data.Student;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class App
{
    // A list to hold all students loaded or created during the program
    private static ArrayList<Student> students = new ArrayList<>();

    // A list to hold the four houses (Gryffindor, etc.)
    private static ArrayList<House> houses = new ArrayList<>();

    // Constructor (currently empty, but needed for completeness)
    public App()
    {
    }

    // The main entry point for the application logic
    public static void start()
    {
        System.out.println("Welcome to platform 9 3/4.");

        // Load students from file and initialize houses
        loadStudents();

        // Start the main menu loop
        showMenu();
    }

    // Loads student data from a CSV file and populates the students list
    private static void loadStudents()
    {
        // Initialize the four known houses
        houses.add(new House("Gryffindor"));
        houses.add(new House("Hufflepuff"));
        houses.add(new House("Ravenclaw"));
        houses.add(new House("Slytherin"));

        try
        {
            // Open the CSV file
            File file = new File("students.csv");
            Scanner scan = new Scanner(file);

            // Define the delimiter: ; and line breaks
            scan.useDelimiter("[;\r\n]+");

            // Skip the header line if it exists
            if (scan.hasNextLine())
            {
                scan.nextLine();
            }

            // Read the file data line by line
            while (scan.hasNext())
            {
                String name = scan.next().trim();
                String houseName = scan.next().trim();
                int age = Integer.parseInt(scan.next().trim());

                // Find the matching house object by name
                House house = null;
                for (House h : houses)
                {
                    if (h.getName().equalsIgnoreCase(houseName))
                    {
                        house = h;
                        break;
                    }
                }

                // If a valid house was found, create a Student and add to list
                if (house != null)
                {
                    students.add(new Student(name, house, age));
                }
                else
                {
                    // Show warning if the house name is unknown
                    System.out.println("Unknown house '" + houseName + "' for student " + name);
                }
            }
        }
        catch (FileNotFoundException e)
        {
            // Handle the case where the file does not exist
            System.out.println("File not found.");
        }
        catch (NoSuchElementException | NumberFormatException e)
        {
            // Handle incorrect or corrupt data format in the file
            System.out.println("Invalid student data format. Check the CSV file.");
        }
    }

    // Displays a menu and reacts to user choices in a loop
    private static void showMenu()
    {
        TextUI ui = new TextUI(); // UI helper class for input/output

        // Define menu options
        ArrayList<String> menuOptions = new ArrayList<>();
        menuOptions.add("List all students");
        menuOptions.add("Create new student");
        menuOptions.add("Edit existing student");
        menuOptions.add("Delete student from list");
        menuOptions.add("Exit program");

        while (true)
        {
            // Prompt user for input using TextUI
            int choice = ui.promptMenu("Student Menu", menuOptions, true);

            // Handle the menu choice
            switch (choice)
            {
                case 0:
                    // Exit the program safely after saving data
                    System.out.println("Exiting program.");
                    saveStudents();
                    System.exit(0);
                    break;
                case 1:
                    listAllStudents(); // Show all students
                    break;
                case 2:
                    createNewStudent(); // Create a new student
                    break;
                case 3:
                    editStudent();
                    break;
                case 4:
                    deleteStudent();
                    break;
                default:
                    // If the input doesn't match a valid option
                    System.out.println("Invalid choice, try again.");
            }
        }
    }

    // Prints out all students in the system
    private static void listAllStudents()
    {
        if (students.isEmpty())
        {
            // No students to list
            System.out.println("No students found.");
            return;
        }

        // Print all students' details
        System.out.println("List of students:");
        for (Student s : students)
        {
            System.out.printf("Name: %s, House: %s, Age: %d%n", s.getName(), s.getHouse(), s.getAge());
        }
    }

    // Creates a new student by prompting the user for details
    private static void createNewStudent()
    {
        TextUI ui = new TextUI(); // For user input

        // Ask for name
        System.out.print("Enter student name: ");
        String name = ui.promptString();

        // Ask the user to choose a house
        System.out.println("Choose a house:");
        ArrayList<String> houseOptions = new ArrayList<>();
        for (House h : houses)
        {
            houseOptions.add(h.getName());
        }

        // Get the user's choice (returns index)
        int houseChoice = ui.promptMenuOptions(houseOptions, false);
        House house = houses.get(houseChoice);

        // Ask for age
        System.out.print("Enter student age: ");
        int age = ui.promptInt();

        // Create and store the new student
        Student newStudent = new Student(name, house, age);
        students.add(newStudent);

        System.out.println("Student created successfully.");
    }

    // Saves all students back into the CSV file
    private static void saveStudents()
    {
        Scanner scan = new Scanner(System.in);
        boolean tryToSave = true;

        System.out.println("Saving students");

        while (tryToSave)
        {
            try
            {
                // Open the file for writing
                File file = new File("students.csv");
                PrintStream output = new PrintStream(file);

                // Write CSV header
                output.println("name;house;age");

                // Write each student's data
                for (Student s : students)
                {
                    output.printf("%s;%s;%d%n", s.getName(), s.getHouse(), s.getAge());
                }

                System.out.println("Students saved successfully!");
                tryToSave = false; // Stop retrying
            }
            catch (FileNotFoundException e)
            {
                // If saving fails, ask the user whether to retry
                System.out.println("Could not save file. Do you want to try again?\n0) Yes\n1) No");

                String input = scan.nextLine().trim();
                if (!input.equals("0"))
                {
                    tryToSave = false; // Stop retrying if user chooses "No"
                }
            }
        }
    }

    // Edits a students information in the CSV file
    private static void editStudent()
    {

    }

    // Deletes a student from the CSV file
    private static void deleteStudent()
    {
        TextUI ui = new TextUI(); // UI helper class for input/output

        // Define menu options
        ArrayList<String> menuOptions = new ArrayList<>();
        menuOptions.add("Select student from list");
        menuOptions.add("Search for student by name");

        while (true)
        {
            // Prompt user for input using TextUI
            int choice = ui.promptMenu("Delete student", menuOptions, false);

            // Handle the menu choice
            switch (choice)
            {
                case 1:
                    // Return student selected
                    Student studentToDelete = selectStudentFromList();

                    // Remove student if found
                    if (studentToDelete != null)
                    {
                        students.remove(studentToDelete);
                        System.out.println("Student deleted: " + studentToDelete.getName());
                    }
                    else
                    {
                        System.out.println("No student selected.");
                    }
                    return; // Go out of delete student once deleted
                case 2:
                    selectStudentBySearch();
                    return; // Go out of delete student once deleted
                default:
                    System.out.println("Invalid choice, try again.");
            }
        }
    }


    private static void selectStudentBySearch()
    {
        // TASK 7 (where I've come to)
        TextUI ui = new TextUI();
        String searchFor = ui.promptString();

        System.out.println("You have picked by search");
    }

    private static Student selectStudentFromList()
    {
        TextUI ui = new TextUI();
        ArrayList<String> studentNames = new ArrayList<>();
        for (Student s : students)
        {
            studentNames.add(s.getName());
        }

        int studentIndex = ui.promptMenu("Students to delete", studentNames, false)-1;

        Student selected = students.get(studentIndex);

        System.out.println("You picked: " + selected.getName());

        return selected;
    }
}

