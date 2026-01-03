import java.time.LocalDate;

public class EmployeeManager {

    public static void main(String[] args) {

        // Setup Organizations
        Organization google = new Organization("Google", 150000);

        // Create Employees
        Employee emp1 = new Employee("John Doe", "Male", LocalDate.of(1990, 5, 15),
                "Software Engineer", google);

        Employee emp2 = new Employee("Jane Smith", "Female", LocalDate.of(1985, 1, 20),
                "Product Manager", google);

        System.out.println("--- Lab Assignment 4: Employee Artist Test ---");

        // 1. Demonstrate the Artistic Capability
        System.out.println("\nEmployee 1 (" + emp1.getName() + "):");
        emp1.displayArtisticSkill(); // inherited from Artist (default method)
        emp1.performArt();          // mandatory method from Artist interface

        // 2. Demonstrate the other Employee
        System.out.println("\nEmployee 2 (" + emp2.getName() + "):");
        emp2.performArt();

        // 3. You can also treat the Employee object as an Artist object
        Artist artisticEmployee = emp2;
        System.out.println("\nCasting Test: ");
        artisticEmployee.performArt();
    }
}