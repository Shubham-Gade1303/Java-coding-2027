package January2027.ConsoleBase.StudentManagement.src;
import java.util.*;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentService service = new StudentService();

        int choice = 0;

        do {

            System.out.println("\n================================");
            System.out.println("   STUDENT MANAGEMENT SYSTEM");
            System.out.println("================================");

            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.print("Enter Your Choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
                continue;
            }

            switch (choice) {

                case 1:

                    System.out.print("Enter Student ID: ");
                    int id = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Student Age: ");
                    int age = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Student Course: ");
                    String course = sc.nextLine();

                    Student student =
                            new Student(id, name, age, course);

                    service.addStudent(student);

                    break;

                case 2:

                    service.viewStudents();

                    break;

                case 3:

                    System.out.print("Enter Student ID: ");
                    int searchId = Integer.parseInt(sc.nextLine());

                    service.searchStudent(searchId);

                    break;

                case 4:

                    System.out.print("Enter Student ID: ");
                    int updateId = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter New Age: ");
                    int newAge = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter New Course: ");
                    String newCourse = sc.nextLine();

                    service.updateStudent(
                            updateId, newName, newAge, newCourse
                    );

                    break;

                case 5:

                    System.out.print("Enter Student ID: ");
                    int deleteId = Integer.parseInt(sc.nextLine());

                    service.deleteStudent(deleteId);

                    break;

                case 6:

                    System.out.println("Thank You!");
                    System.out.println("Application Closed.");

                    break;

                default:

                    System.out.println("Invalid Choice!");

            }

        } while (choice != 6);

        sc.close();
    }
}

