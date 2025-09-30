package hogwarts.test;

import hogwarts.data.Course;
import hogwarts.data.House;
import hogwarts.data.Student;
import hogwarts.data.Teacher;

public class Test
{
    public static void main(String[] args)
    {
        House house = new House("Gryffindor");
        House house2 = new House("Slytherin");
        House house3 = new House("Hufflepuff");
        House house4 = new House("Ravenclaw");

        Teacher teacher = new Teacher("Severus Snape", house2);

        Student student = new Student("Harry Potter" , house, 11);
        Student student1 = new Student("Hermione Granger", house, 11);
        Student student2 = new Student("Ronald Weasley", house, 11);

        Course course = new Course("potions", teacher);

        course.addStudent(student);
        course.addStudent(student1);
        course.addStudent(student2);

        System.out.println("Course: " + course.getName());
        System.out.println(" with teacher " + course.getTeacher());
        System.out.println(" has the following students: ");
        System.out.println(course.getStudents());
    }
}
