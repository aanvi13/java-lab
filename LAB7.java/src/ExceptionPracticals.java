// save as ExceptionPracticals.java
import java.util.InputMismatchException;
import java.util.Scanner;

public class ExceptionPracticals {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n--- Exception Handling Practicals ---");
            System.out.println("1. ArithmeticException demo");
            System.out.println("2. Multiple-catch with finally demo");
            System.out.println("3. Throw (age check) demo");
            System.out.println("4. Throws (divideNumbers) demo");
            System.out.println("5. Custom exception (NegativeNumberException) demo");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");
            int opt;
            try {
                opt = sc.nextInt();
                sc.nextLine(); // consume newline
            } catch (InputMismatchException ime) {
                System.out.println("Please enter a valid integer option.");
                sc.nextLine();
                continue;
            }

            try {
                switch (opt) {
                    case 1 -> arithmeticDemo(sc);
                    case 2 -> multipleCatchFinallyDemo(sc);
                    case 3 -> throwAgeDemo(sc);
                    case 4 -> throwsDivideDemo(sc);
                    case 5 -> customExceptionDemo(sc);
                    case 0 -> {
                        System.out.println("Goodbye.");
                        sc.close();
                        return;
                    }
                    default -> System.out.println("Invalid option.");
                }
            } catch (Exception e) {
                // Top-level fallback if anything unexpected bubbles up
                System.out.println("An unexpected error occurred: " + e);
            }
        }
    }

    // 1. Demonstrate handling ArithmeticException
    private static void arithmeticDemo(Scanner sc) {
        System.out.println("\nArithmeticException demo: divide a by b");
        System.out.print("Enter integer a: ");
        int a = sc.nextInt();
        System.out.print("Enter integer b: ");
        int b = sc.nextInt();
        try {
            int result = a / b;                      // may throw ArithmeticException
            System.out.println("Result: " + result);
        } catch (ArithmeticException ae) {
            System.out.println("Caught ArithmeticException: " + ae.getMessage());
        }
    }

    // 2. Multiple catch with finally
    private static void multipleCatchFinallyDemo(Scanner sc) {
        System.out.println("\nMultiple-catch + finally demo");
        System.out.print("Enter array size (integer): ");
        try {
            int size = sc.nextInt();
            int[] arr = new int[size];
            System.out.print("Enter index to access: ");
            int idx = sc.nextInt();
            try {
                System.out.println("arr[" + idx + "] = " + arr[idx]);
            } catch (ArrayIndexOutOfBoundsException aioobe) {
                System.out.println("Caught ArrayIndexOutOfBoundsException: " + aioobe.getMessage());
            } catch (Exception e) {
                System.out.println("Caught general Exception: " + e);
            } finally {
                System.out.println("Finally block executed (clean-up if needed).");
            }
        } catch (NegativeArraySizeException nase) {
            System.out.println("Cannot create array of negative size: " + nase.getMessage());
        } catch (InputMismatchException ime) {
            System.out.println("Invalid input type: " + ime.getMessage());
            sc.nextLine(); // clear
        }
    }

    // 3. Implement throw: age check and throw ArithmeticException if <18
    private static void throwAgeDemo(Scanner sc) {
        System.out.println("\nThrow demo (age check) - will throw ArithmeticException if age < 18");
        System.out.print("Enter your age: ");
        try {
            int age = sc.nextInt();
            // explicit throw
            if (age < 18) {
                throw new ArithmeticException("Age must be 18 or older.");
            }
            System.out.println("Age accepted: " + age);
        } catchx (ArithmeticException ae) {
            System.out.println("Caught exception: " + ae.getMessage());
        } catch (InputMismatchException ime) {
            System.out.println("Please enter a valid integer for age.");
            sc.nextLine();
        }
    }

    // 4. Implement throws: divideNumbers method declares throws ArithmeticException
    private static void throwsDivideDemo(Scanner sc) {
        System.out.println("\nThrows demo: divideNumbers(int a, int b) that declares throws ArithmeticException");
        System.out.print("Enter integer a: ");
        int a = sc.nextInt();
        System.out.print("Enter integer b: ");
        int b = sc.nextInt();

        try {
            int r = divideNumbers(a, b); // call inside try-catch to handle possible ArithmeticException
            System.out.println("Result of " + a + " / " + b + " = " + r);
        } catch (ArithmeticException ae) {
            System.out.println("Caught ArithmeticException: " + ae.getMessage());
        }
    }

    // method that declares throws ArithmeticException
    private static int divideNumbers(int a, int b) throws ArithmeticException {
        // integer division; will throw ArithmeticException if b == 0
        return a / b;
    }

    // 5. Build a custom exception NegativeNumberException and demo
    private static void customExceptionDemo(Scanner sc) {
        System.out.println("\nCustom exception demo: NegativeNumberException");
        System.out.print("Enter a number: ");
        try {
            int n = sc.nextInt();
            try {
                checkNonNegative(n);
                System.out.println("Square: " + (n * n));
            } catch (NegativeNumberException nne) {
                System.out.println("Caught NegativeNumberException: " + nne.getMessage());
            }
        } catch (InputMismatchException ime) {
            System.out.println("Please type a valid integer.");
            sc.nextLine();
        }
    }

    private static void checkNonNegative(int n) throws NegativeNumberException {
        if (n < 0) {
            throw new NegativeNumberException("Number is negative: " + n);
        }
    }
}
