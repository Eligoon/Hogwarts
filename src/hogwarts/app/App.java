package hogwarts.app;

import hogwarts.app.ui.TextUI;
import hogwarts.data.House;
import hogwarts.data.Student;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class App
{

    private static ArrayList<Student> students = new ArrayList<>();
    private static ArrayList<House> houses = new ArrayList<>();

    public App()
    {

    }

    public static void start()
    {
        System.out.println("Welcome to platform 9 3/4.");
        loadStudents();
        showMenu();
    }

    private static void loadStudents()
    {
        houses.add(new House("Gryffindor"));
        houses.add(new House("Hufflepuff"));
        houses.add(new House("Ravenclaw"));
        houses.add(new House("Slytherin"));

        try
        {
            File file = new File("students.csv");
            Scanner scan = new Scanner(file);
            scan.useDelimiter("[;\r\n]+");

            if (scan.hasNextLine())
            {
                scan.nextLine(); // Skip header
            }

            while (scan.hasNext())
            {
                String name = scan.next().trim();
                String houseName = scan.next().trim();
                int age = Integer.parseInt(scan.next().trim());

                House house = null;
                for (House h : houses)
                {
                    if (h.getName().equalsIgnoreCase(houseName))
                    {
                        house = h;
                        break;
                    }
                }

                if (house != null)
                {
                    students.add(new Student(name, house, age));
                } else
                {
                    System.out.println("Unknown house '" + houseName + "' for student " + name);
                }
            }
        } catch (FileNotFoundException e)
        {
            System.out.println("File not found.");
        } catch (NoSuchElementException | NumberFormatException e)
        {
            System.out.println("Invalid student data format. Check the CSV file.");
        }
    }


    private static void showMenu()
    {
        TextUI ui = new TextUI();

        ArrayList<String> options = new ArrayList<>();
        options.add("Exit program");
        options.add("List all students");
        options.add("Create new student");

        while (true)
        {
            System.out.println("""
                    Student Menu
                    ------------
                    """);
            int choice = ui.promptInt(options);
            switch (choice)
            {
                case 0:
                    System.out.println("Exiting program.");
                    saveStudents();
                    System.exit(0);
                    break;
                case 1:
                    listAllStudents();
                    break;
                case 2:
                    createNewStudent();
                    break;
                default:
                    System.out.println("Invalid choice, try again.");
            }
        }
    }

    private static void listAllStudents()
    {
        if (students.isEmpty())
        {
            System.out.println("No students found.");
            return;
        }

        System.out.println("List of students:");
        for (Student s : students)
        {
            System.out.printf("Name: %s, House: %s, Age: %d%n", s.getName(), s.getHouse(), s.getAge());
        }
    }

    private static void createNewStudent()
    {
        TextUI ui = new TextUI();

        System.out.print("Enter student name: ");
        String name = ui.promptString();


        System.out.println("Choose a house:");
        ArrayList<String> houseOptions = new ArrayList<>();
        for (House h : houses)
        {
            houseOptions.add(h.getName());
        }
        int houseChoice = ui.promptInt(houseOptions);
        House house = houses.get(houseChoice);

        System.out.print("Enter student age: ");
        int age = ui.promptInt();


        Student newStudent = new Student(name, house, age);
        students.add(newStudent);

        System.out.println("Student created successfully.");
    }

    private static void saveStudents()
    {
        Scanner scan = new Scanner(System.in);
        boolean tryToSave = true;
        System.out.println("Saving students");

        while (tryToSave)
        {
            try
            {
                File file = new File("students.csv");
                PrintStream output = new PrintStream(file);
                output.println("name;house;age");
                for (Student s : students)
                {
                    output.printf("%s;%s;%d%n", s.getName(), s.getHouse(), s.getAge());
                }
                System.out.println("Students saved successfully!");
                tryToSave = false;
            } catch (FileNotFoundException e)
            {
                System.out.println("Could not save file. Do you want to try again?\n0) Yes\n1) No");

                String input = scan.nextLine().trim();
                if (!input.equals("0"))
                {
                    tryToSave = false;
                }
            }

        }
    }


}
