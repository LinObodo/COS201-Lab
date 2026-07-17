import model.Course;
import service.CourseManager;
import service.FileManager;
import util.InputValidator;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        CourseManager manager = new CourseManager();

        // Automatically load saved courses
        manager.setCourses(FileManager.loadCourses());

        
        System.out.println("\n======================================");
	System.out.println("MIVA OPEN UNIVERSITY");
	System.out.println("LAB PROJECT \n BY");
        System.out.println("LINDA OBODO");
        System.out.println("======================================");

        System.out.println(manager.getCourseCount() + " course(s) loaded.\n");

        int choice;

        do {

            System.out.println("\n======================================");
            System.out.println(" STUDENT COURSE MANAGEMENT SYSTEM");
            System.out.println("======================================");
            System.out.println("1. Add Course");
            System.out.println("2. View Courses");
            System.out.println("3. Search Course");
            System.out.println("4. Compute Total Units");
            System.out.println("5. Save Courses");
            System.out.println("6. Load Courses");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            while (!scanner.hasNextInt()) {
                System.out.print("Please enter a valid number: ");
                scanner.next();
            }

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Course Code: ");
                    String code = scanner.nextLine();

                    if (!InputValidator.isValidCourseCode(code)) {
                        System.out.println("Invalid Course Code.");
                        break;
                    }

                    System.out.print("Course Title: ");
                    String title = scanner.nextLine();

                    if (!InputValidator.isValidCourseTitle(title)) {
                        System.out.println("Invalid Course Title.");
                        break;
                    }

                    System.out.print("Course Unit: ");

                    while (!scanner.hasNextInt()) {
                        System.out.print("Enter a valid number: ");
                        scanner.next();
                    }

                    int unit = scanner.nextInt();
                    scanner.nextLine();

                    if (!InputValidator.isValidUnit(unit)) {
                        System.out.println("Invalid Course Unit.");
                        break;
                    }

                    Course course = new Course(code, title, unit);

                    if (manager.addCourse(course)) {
                        System.out.println("\nCourse Added Successfully.");
                    } else {
                        System.out.println("\nCourse Code Already Exists.");
                    }

                    break;

                case 2:

                    manager.displayCourses();

                    break;

                case 3:

                    System.out.print("Enter Course Code: ");
                    String searchCode = scanner.nextLine();

                    Course found = manager.searchCourse(searchCode);

                    if (found != null) {
                        System.out.println("\nCourse Found:");
                        System.out.println(found);
                    } else {
                        System.out.println("\nCourse Not Found.");
                    }

                    break;

                case 4:

                    System.out.println("\nTotal Units: "
                            + manager.getTotalUnits());

                    break;

                case 5:

                    FileManager.saveCourses(manager.getCourses());

                    break;

                case 6:

                    manager.setCourses(FileManager.loadCourses());

                    System.out.println("\n"
                            + manager.getCourseCount()
                            + " course(s) loaded.");

                    break;

                case 7:

                    FileManager.saveCourses(manager.getCourses());

                    System.out.println("\nCourses saved successfully.");
                    System.out.println("Thank you for using the system.");

                    break;

                default:

                    System.out.println("\nInvalid Choice.");

            }

        } while (choice != 7);

        scanner.close();

    }
}