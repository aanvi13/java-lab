import java.time.LocalDate;
import java.util.Objects;

public class Person {
    private String name;
    private String gender;
    private LocalDate birthday; // Using LocalDate for clean date handling

    // Constructor
    public Person(String name, String gender, LocalDate birthday) {
        this.name = name;
        this.gender = gender;
        this.birthday = birthday;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getGender() {
        return gender;
    }

    public LocalDate getBirthday() {
        return birthday;
    }

    // Comparison Rule: Two Persons are equal if Name, Gender, AND Birthday are equal.
    @Override
    public boolean equals(Object obj) {
        // 1. Quick check
        if (this == obj) return true;
        // 2. Check for null or type mismatch
        // Note: We check if obj is an instance of Person, allowing subclasses (Employee) to be compared.
        if (!(obj instanceof Person)) return false;

        // 3. Downcast and compare properties
        Person other = (Person) obj;

        // Compare Name, Gender, and Birthday
        return this.name.equalsIgnoreCase(other.name) &&
                this.gender.equalsIgnoreCase(other.gender) &&
                Objects.equals(this.birthday, other.birthday);
    }

    // It's good practice to override hashCode() when overriding equals()
    @Override
    public int hashCode() {
        return Objects.hash(name.toLowerCase(), gender.toLowerCase(), birthday);
    }

    @Override
    public String toString() {
        return "Name: " + name + ", Gender: " + gender + ", Birthday: " + birthday;
    }
}
