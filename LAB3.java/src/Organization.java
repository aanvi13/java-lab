public class Organization {
    private String orgName;
    private int numEmployees;

    // Constructor
    public Organization(String orgName, int numEmployees) {
        this.orgName = orgName;
        this.numEmployees = numEmployees;
    }

    // Getters
    public String getOrgName() {
        return orgName;
    }

    public int getNumEmployees() {
        return numEmployees;
    }

    // Comparison Rule: Organizations with the same name are equal.
    @Override
    public boolean equals(Object obj) {
        // 1. Quick check: Are they the same object reference?
        if (this == obj) return true;
        // 2. Check for null or type mismatch
        if (obj == null || getClass() != obj.getClass()) return false;

        // 3. Downcast and compare
        Organization other = (Organization) obj;
        return this.orgName.equalsIgnoreCase(other.orgName);
    }

    @Override
    public String toString() {
        return orgName + " (Employees: " + numEmployees + ")";
    }
}
