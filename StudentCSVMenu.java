import java.io.*;
import java.util.*;

public class StudentCSVMenu {
    private static final String FILE_NAME = "students.csv";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nStudent Records Menu");
            System.out.println("1. Add new student(s)");
            System.out.println("2. Search student by registration number");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    addStudents(scanner);
                    break;
                case 2:
                    searchStudent(scanner);
                    break;
                case 3:
                    System.out.println("Exiting program...");
                    return; // end the program
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    // Method to add students
    private static void addStudents(Scanner scanner) {
        try {
            FileWriter writer = new FileWriter(FILE_NAME, true); // append mode
            BufferedWriter bw = new BufferedWriter(writer);

            System.out.print("Enter number of students to record: ");
            int n = scanner.nextInt();
            scanner.nextLine(); // consume newline

            for (int i = 0; i < n; i++) {
                System.out.println("\nEnter details for student " + (i + 1));

                System.out.print("Registration Number: ");
                String regNo = scanner.nextLine();

                System.out.print("Name: ");
                String name = scanner.nextLine();

                System.out.print("Unit Score 1: ");
                int score1 = scanner.nextInt();

                System.out.print("Unit Score 2: ");
                int score2 = scanner.nextInt();

                System.out.print("Unit Score 3: ");
                int score3 = scanner.nextInt();
                scanner.nextLine(); // consume newline

                // Write to CSV file
                bw.write(regNo + "," + name + "," + score1 + "," + score2 + "," + score3);
                bw.newLine();
            }

            bw.close();
            System.out.println("Student records saved to " + FILE_NAME);

        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }

    // Method to search for a student
    private static void searchStudent(Scanner scanner) {
        try {
            while (true) {
                System.out.print("\nEnter registration number to search (or type 'exit' to go back to menu): ");
                String searchRegNo = scanner.nextLine();

                if (searchRegNo.equalsIgnoreCase("exit")) {
                    break; // return to menu
                }

                BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
                String line;
                boolean found = false;

                while ((line = br.readLine()) != null) {
                    String[] data = line.split(",");
                    if (data[0].equalsIgnoreCase(searchRegNo)) {
                        System.out.println("\nStudent Found:");
                        System.out.println("Registration Number: " + data[0]);
                        System.out.println("Name: " + data[1]);
                        System.out.println("Unit Score 1: " + data[2]);
                        System.out.println("Unit Score 2: " + data[3]);
                        System.out.println("Unit Score 3: " + data[4]);
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    System.out.println("No student found with registration number " + searchRegNo);
                }

                br.close();
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}