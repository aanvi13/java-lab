import java.io.*;

public class ObjectStreamExample {
    public static void main(String[] args) {
        String path = "/Users/aanvisharma/Desktop/employee.dat";

        // Create objects
        Employee harry = new Employee("Harry Hacker", 50000, 1989, 10, 1);
        Manager boss = new Manager("Carl Cracker", 80000, 1987, 12, 15);
        boss.setSecretary(harry); // boss holds reference to harry

        // Write objects
        try (ObjectOutputStream out = new ObjectOutputStream(
                new FileOutputStream(path))) {

            out.writeObject(harry);
            out.writeObject(boss);
            System.out.println("Wrote objects to " + path);

        } catch (IOException e) {
            e.printStackTrace();
            return;
        }

        // Read objects back
        try (ObjectInputStream in = new ObjectInputStream(
                new FileInputStream(path))) {

            Employee e1 = (Employee) in.readObject();
            Employee e2 = (Employee) in.readObject();

            System.out.println("Read objects back:");
            System.out.println(e1.toString());
            System.out.println(e2.toString());

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
