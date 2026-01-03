import java.io.*;

public class DataOutputStreamExample {

    static final double[] price = { 15.43, 10.12, 50.8, 249.56, 18.99 };
    static final int[] qty = { 10, 23, 45, 14, 2 };
    static final String[] items = { "board", "mike", "ebook", "ups", "pen drive" };

    public static void main(String[] args) {
        try {
            DataOutputStream out = new DataOutputStream(
                    new BufferedOutputStream(
                            new FileOutputStream("/Users/aanvisharma/Desktop/data.txt")
                    )
            );

            for (int i = 0; i < price.length; i++) {
                out.writeUTF(items[i]);
                out.writeInt(qty[i]);
                out.writeDouble(price[i]);
            }

            System.out.println("Data successfully written to data.txt!");

            out.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
