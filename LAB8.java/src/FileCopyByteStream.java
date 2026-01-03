import java.io.*;

public class FileCopyByteStream {
    public static void main(String[] args) {

        // read from src/file.txt
        String input = "src/file.txt";

        // write to src/output.txt
        String output = "src/output.txt";

        try (FileInputStream in = new FileInputStream(input);
             FileOutputStream out = new FileOutputStream(output)) {

            int c;
            while ((c = in.read()) != -1) {
                out.write(c);
            }

            System.out.println("Copied successfully to output.txt");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
