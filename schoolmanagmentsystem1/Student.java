package schoolmanagmentsystem1;

import java.util.ArrayList;
import java.util.List;

public class Student extends Person {
    private final List<Enrollment> enrollments;

    public Student(String name, int id) {
        super(name, id);
        enrollments = new ArrayList<>();
    }

    @Override
    public String getRole() {
        return "Student";
    }

    public void addEnrollment(Enrollment e) throws EnrollmentException {
        if (enrollments.contains(e)) {
            throw new EnrollmentException("Student is already enrolled in this course.");
        }
        enrollments.add(e);
    }

    public List<Enrollment> getEnrollments() {
        return enrollments;
    }
}
