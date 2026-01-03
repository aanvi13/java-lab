import java.io.*;

public class DataInputStreamExample {
    public static void main(String[] args) {
        String path = "/Users/aanvisharma/Desktop/data.txt";

        try (DataInputStream in = new DataInputStream(
                new BufferedInputStream(new FileInputStream(path)))) {

            // Read until EOFException is thrown
            while (true) {
                try {
                    String item = in.readUTF();   // was written with writeUTF
                    int qty = in.readInt();
                    double price = in.readDouble();

                    System.out.printf("%s - Qty: %d - Price: %.2f%n", item, qty, price);
                } catch (EOFException eof) {
                    // reached end of file
                    break;
                }
            }

        } catch (FileNotFoundException fnf) {
            System.err.println("File not found: " + fnf.getMessage());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
