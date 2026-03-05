import java.io.*;
import java.util.Scanner;

public class FileOperations {
    private static final String FILE_NAME = "example.txt";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nFile Operations Menu");
            System.out.println("1. Write to file (overwrite)");
            System.out.println("2. Read from file");
            System.out.println("3. Append to file");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    writeFile(scanner);
                    break;
                case 2:
                    readFile();
                    break;
                case 3:
                    appendFile(scanner);
                    break;
                case 4:
                    System.out.println("Exiting program...");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    // Write into file (overwrite existing content)
    private static void writeFile(Scanner scanner) {
        try {
            FileWriter writer = new FileWriter(FILE_NAME); // overwrite mode
            BufferedWriter bw = new BufferedWriter(writer);

            System.out.print("Enter text to write into file: ");
            String text = scanner.nextLine();

            bw.write(text);
            bw.newLine();
            bw.close();

            System.out.println("File written successfully.");
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }

    // Read from file
    private static void readFile() {
        try {
            BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
            String line;
            System.out.println("\nFile Content");
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            br.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found. Please write to the file first.");
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    // Append into file
    private static void appendFile(Scanner scanner) {
        try {
            FileWriter writer = new FileWriter(FILE_NAME, true); // append mode
            BufferedWriter bw = new BufferedWriter(writer);

            System.out.print("Enter text to append into file: ");
            String text = scanner.nextLine();

            bw.write(text);
            bw.newLine();
            bw.close();

            System.out.println("Text appended successfully.");
        } catch (IOException e) {
            System.out.println("Error appending to file: " + e.getMessage());
        }
    }
}