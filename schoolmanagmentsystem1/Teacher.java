package schoolmanagmentsystem1;

public class Teacher extends Person {
    private String subject;

    public Teacher(String name, int id, String subject) {
        super(name, id);
        this.subject = subject;
    }

    @Override
    public String getRole() {
        return "Teacher";
    }

    public String getSubject() {
        return subject;
    }
}
