package gradebookapp;

import java.util.Scanner;

public class GradebookApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Gradebook gradebook = new Gradebook(10); // capacity = 10 students
        int choice;

        do {
            System.out.println("\n===== Gradebook Menu =====");
            System.out.println("1. Add Undergraduate");
            System.out.println("2. Add Postgraduate");
            System.out.println("3. Print Report");
            System.out.println("4. Find Top Student");
            System.out.println("5. Search Student by Name");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    sc.nextLine(); // consume newline
                    System.out.print("Enter name: ");
                    String ugName = sc.nextLine();
                    int[] ugMarks = new int[3];
                    for (int i = 0; i < ugMarks.length; i++) {
                        System.out.print("Enter mark " + (i + 1) + ": ");
                        ugMarks[i] = sc.nextInt();
                    }
                    gradebook.addStudent(new Undergraduate(ugName, ugMarks));
                }

                case 2 -> {
                    sc.nextLine();
                    System.out.print("Enter name: ");
                    String pgName = sc.nextLine();
                    int[] pgMarks = new int[3];
                    for (int i = 0; i < pgMarks.length; i++) {
                        System.out.print("Enter mark " + (i + 1) + ": ");
                        pgMarks[i] = sc.nextInt();
                    }
                    gradebook.addStudent(new Postgraduate(pgName, pgMarks));
                }

                case 3 -> gradebook.printReport();
                    
                case 4 -> {
                    Student top = gradebook.findTopStudent();
                    if (top != null) {
                        System.out.println("Top Student: " + top.getName() +
                                " (Average: " + top.getAverage() + ")");
                    } else {
                        System.out.println("No students available.");
                    }
                }

                case 5 -> {
                    sc.nextLine();
                    System.out.print("Enter name to search: ");
                    String searchName = sc.nextLine();
                    Student found = gradebook.searchByName(searchName);
                    if (found != null) {
                        System.out.println("Found: " + found.getName() +
                                " (Average: " + found.getAverage() + ")");
                    } else {
                        System.out.println("Student not found.");
                    }
                }

                case 6 -> ExitSeriesApplication();

                default -> System.out.println("Invalid choice!");
            }
        } while (true);
    }

    public static void ExitSeriesApplication() {
        System.out.println("Exiting application...");
        System.exit(0);
    }
}
