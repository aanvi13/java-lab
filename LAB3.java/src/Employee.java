import java.time.LocalDate;

// Employee extends the identity (Person) AND implements the capability (Artist)
public class Employee extends Person implements Artist {
    private String jobTitle;
    private Organization organization;

    // Constructor
    public Employee(String name, String gender, LocalDate birthday, String jobTitle, Organization organization) {
        super(name, gender, birthday);
        this.jobTitle = jobTitle;
        this.organization = organization;
    }

    // MANDATORY implementation of the method defined in the Artist interface
    @Override
    public void performArt() {
        System.out.println(getName() + " is performing art related to their job, a perfect combination!");
    }

    // Getters and toString (Same as before)
    public String getJobTitle() {
        return jobTitle;
    }

    public Organization getOrganization() {
        return organization;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nJob Title: " + jobTitle +
                "\nOrganization: " + organization.getOrgName();
    }
}