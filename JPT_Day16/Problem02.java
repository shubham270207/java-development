package JPT_Day16;

import java.io.*;
import java.util.*;

class Student {
    int id;
    String name;
    String email;
    String course;

    Student(int id, String name, String email, String course) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.course = course;
    }

    public String toFileFormat() {
        return id + "," + name + "," + email + "," + course;
    }

    public void display() {
        System.out.println("------------------------------");
        System.out.println("Student ID   : " + id);
        System.out.println("Student Name : " + name);
        System.out.println("Email        : " + email);
        System.out.println("Course       : " + course);
    }
}

public class Problem02 {

    static Scanner sc = new Scanner(System.in);
    static String fileName = "students.txt";

    // Read student records from file
    public static ArrayList<Student> readRecords() {

        ArrayList<Student> students = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(
                new FileReader(fileName))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",", -1);

                if (data.length != 4) {
                    System.out.println("Skipping invalid record: " + line);
                    continue;
                }

                try {
                    int id = Integer.parseInt(data[0]);

                    Student s = new Student(
                        id, data[1], data[2], data[3]
                    );

                    students.add(s);

                } catch (NumberFormatException e) {
                    System.out.println("Invalid ID in record: " + line);
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("Student file not found. Starting with empty records.");
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        return students;
    }

    // Add student record
    public static void addRecord() {

        try {
            System.out.print("Enter Student ID: ");
            int id = Integer.parseInt(sc.nextLine());

            if (id <= 0) {
                System.out.println("ID must be positive!");
                return;
            }

            // Check duplicate ID
            ArrayList<Student> students = readRecords();

            for (Student s : students) {
                if (s.id == id) {
                    System.out.println("Student ID already exists!");
                    return;
                }
            }

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine().trim();

            System.out.print("Enter Email: ");
            String email = sc.nextLine().trim();

            System.out.print("Enter Course: ");
            String course = sc.nextLine().trim();

            if (name.isEmpty() || email.isEmpty() || course.isEmpty()) {
                System.out.println("Fields cannot be empty!");
                return;
            }

            Student student = new Student(id, name, email, course);

            // Append mode: true prevents overwriting
            try (BufferedWriter bw = new BufferedWriter(
                    new FileWriter(fileName, true))) {

                bw.write(student.toFileFormat());
                bw.newLine();

                System.out.println("Student record added successfully!");

            } catch (IOException e) {
                System.out.println("Error writing file: " + e.getMessage());
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid ID! Enter numbers only.");
        }
    }

    // View all student records
    public static void viewRecords() {

        ArrayList<Student> students = readRecords();

        if (students.isEmpty()) {
            System.out.println("No student records found!");
            return;
        }

        System.out.println("\n===== ALL STUDENT RECORDS =====");

        for (Student s : students) {
            s.display();
        }
    }

    // Search student by ID
    public static void searchById() {

        try {
            System.out.print("Enter Student ID to search: ");
            int searchId = Integer.parseInt(sc.nextLine());

            ArrayList<Student> students = readRecords();

            for (Student s : students) {
                if (s.id == searchId) {
                    System.out.println("\nStudent Found!");
                    s.display();
                    return;
                }
            }

            System.out.println("Student record not found!");

        } catch (NumberFormatException e) {
            System.out.println("Invalid ID! Enter numbers only.");
        }
    }

    // Main method
    public static void main(String[] args) {

        System.out.println("Student Record File Manager");
        readRecords();

        while (true) {

            System.out.println("\n========== MENU ==========");
            System.out.println("1. Add Student Record");
            System.out.println("2. View All Records");
            System.out.println("3. Search Student By ID");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");

            String choice = sc.nextLine();

            switch (choice) {

                case "1":
                    addRecord();
                    break;

                case "2":
                    viewRecords();
                    break;

                case "3":
                    searchById();
                    break;

                case "4":
                    System.out.println("Thank you! Exiting program.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Select 1 to 4.");
            }
        }
    }
}
