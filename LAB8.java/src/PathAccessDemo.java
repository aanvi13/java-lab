import java.nio.file.*;
import java.io.IOException;

public class PathAccessDemo {
    public static void main(String[] args) {

        Path filePath = Paths.get("src/file.txt");

        System.out.println("Path: " + filePath);

        try {
            filePath.getFileSystem()
                    .provider()
                    .checkAccess(filePath, AccessMode.READ);

            System.out.println("File CAN be read.");

        } catch (IOException e) {
            System.out.println("File cannot be accessed.");
        }
    }
}
