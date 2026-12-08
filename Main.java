import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;

public class Main {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        loadStudents();

        System.out.println("Student Management System");

        int choice;

        do {
            System.out.println("\n1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudent();
                    break;
                    case 4:
                    updateStudent();
                    break;

                case 5:
                  deleteStudent();
                    break;

               case 6:
                 System.out.println("Thank you!");
                     break;
                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 6);
    }

    static void addStudent() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        students.add(new Student(id, name, age, department));
        saveStudents();

        System.out.println("Student added successfully!");
    }

     static void searchStudent() {

    System.out.print("Enter Student ID: ");
    int id = sc.nextInt();

    boolean found = false;

    for (Student s : students) {
        if (s.id == id) {
            s.displayDetails();
            found = true;
            break;
        }
    }

    if (!found) {
        System.out.println("Student not found!");
    }
}
static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found");
            return;
        }

        for (Student s : students) {
            s.displayDetails();
            System.out.println("----------------");
        }
    }
static void updateStudent() {

    System.out.print("Enter Student ID: ");
    int id = sc.nextInt();
    sc.nextLine();

    boolean found = false;

    for (Student s : students) {

        if (s.id == id) {

            System.out.print("Enter New Name: ");
            s.name = sc.nextLine();

            System.out.print("Enter New Age: ");
            s.age = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter New Department: ");
            s.department = sc.nextLine();

            System.out.println("Student updated successfully!");

            found = true;
            break;
        }
    }

    if (!found) {
        System.out.println("Student not found!");
    }
}
static void deleteStudent() {

    System.out.print("Enter Student ID: ");
    int id = sc.nextInt();

    boolean found = false;

    for (Student s : students) {

        if (s.id == id) {
            students.remove(s);
            System.out.println("Student deleted successfully!");
            found = true;
            break;
        }
    }

    if (!found) {
        System.out.println("Student not found!");
    }
}
static void saveStudents() {

    try (PrintWriter writer = new PrintWriter("students.txt")) {

        for (Student s : students) {
            writer.println(s.id + "|" + s.name + "|" + s.age + "|" + s.department);
        }

        System.out.println("Student details saved successfully!");

    } catch (IOException e) {
        System.out.println("File error: " + e.getMessage());
    }
}
static void loadStudents() {

    File file = new File("students.txt");

    if (!file.exists()) {
        return;
    }

    try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

        String line;

        while ((line = reader.readLine()) != null) {

            String[] data = line.split("\\|", -1);

            if (data.length == 4) {
                int id = Integer.parseInt(data[0]);
                String name = data[1];
                int age = Integer.parseInt(data[2]);
                String department = data[3];

                students.add(new Student(id, name, age, department));
            }
        }

    } catch (IOException | NumberFormatException e) {
        System.out.println("Error loading student details.");
    }
}
}