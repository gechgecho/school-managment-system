package schoolmanagmentsystem1;

public abstract class Person {
    private String name;
    private int id;

    public Person(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public abstract String getRole();

    @Override
    public String toString() {
        return getRole() + ": " + name + " (ID: " + id + ")";
    }
}
