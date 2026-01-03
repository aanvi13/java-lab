import java.io.Serializable;

public class Employee implements Serializable {
    private static final long serialVersionUID = 1L;

    String name;
    double salary;
    int year, month, day;

    public Employee(String name, double salary, int year, int month, int day) {
        this.name = name;
        this.salary = salary;
        this.year = year;
        this.month = month;
        this.day = day;
    }

    @Override
    public String toString() {
        return String.format("%s, salary=%.2f, hired=%04d-%02d-%02d",
                name, salary, year, month, day);
    }
}

