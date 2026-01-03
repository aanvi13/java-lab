import java.nio.file.*;

public class PathDemo {
    public static void main(String[] args) {

        // matches your folder layout
        Path filePath = Paths.get("src/file.txt");

        int count = filePath.getNameCount();

        System.out.println("Path: " + filePath);
        System.out.println("File name: " + filePath.getFileName());
        System.out.println("Number of elements: " + count);

        for (int i = 0; i < count; i++) {
            System.out.println("Element " + i + " = " + filePath.getName(i));
        }
    }
}
