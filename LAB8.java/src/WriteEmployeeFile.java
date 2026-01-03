import java.io.*;
import java.nio.file.*;
import java.util.Scanner;
import static java.nio.file.StandardOpenOption.*;

public class WriteEmployeeFile {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // file created inside /src folder
        Path file = Paths.get("src/Employees.txt");

        String delimiter = ",";
        int QUIT = 999;

        try (BufferedWriter writer =
                     Files.newBufferedWriter(file, CREATE, WRITE)) {

            System.out.print("Enter employee ID (999 to quit): ");
            int id = input.nextInt();
            input.nextLine();

            while (id != QUIT) {

                System.out.print("Enter name: ");
                String name = input.nextLine();

                System.out.print("Enter pay rate: ");
                double pay = input.nextDouble();
                input.nextLine();

                String s = id + delimiter + name + delimiter + pay;
                writer.write(s);
                writer.newLine();

                System.out.print("Enter next employee ID (999 to quit): ");
                id = input.nextInt();
                input.nextLine();
            }

            System.out.println("Employee file written successfully.");

        } catch (IOException e) {
            System.out.println("Error writing file.");
        }
    }
}
