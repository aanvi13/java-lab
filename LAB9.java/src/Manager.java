public class Manager extends Employee {
    private static final long serialVersionUID = 2L;

    Employee secretary;

    public Manager(String name, double salary, int year, int month, int day) {
        super(name, salary, year, month, day);
    }

    public void setSecretary(Employee e) {
        secretary = e;
    }

    @Override
    public String toString() {
        String base = super.toString();
        String sec = (secretary != null) ? ("; secretary=" + secretary.name) : "";
        return base + sec;
    }
}
