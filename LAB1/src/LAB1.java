import java.util.Scanner;

public class LAB1 {


    public static void main(String[] args) {

        try (Scanner scan = new Scanner(System.in)) {

            System.out.print("How many terms of the Fibonacci series do you need? (e.g., 10): ");


            int count = scan.nextInt();


            if (count <= 0) {
                System.out.println("Seriously? Enter a number greater than 0.");
            } else {
                System.out.println("\nFibonacci Series (First " + count + " terms):");
                printFibonacci(count);
            }

        } catch (Exception e) {

            System.err.println("Input Error. Make sure you enter a whole number.");
        }
    }


    private static void printFibonacci(int count) {

        int a = 0, b = 1, next;


        for (int i = 0; i < count; i++) {


            if (i == 0) {
                System.out.print(a + " ");
                continue;
            }
            if (i == 1) {
                System.out.print(b + " ");
                continue;
            }


            next = a + b;


            System.out.print(next + " ");


            a = b;
            b = next;
        }
        System.out.println();
    }
}