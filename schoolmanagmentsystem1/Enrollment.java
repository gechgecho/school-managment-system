package schoolmanagmentsystem1;

import java.util.Objects;

public class Enrollment {
    private Student student;
    private Course course;
    private double grade;

    public Enrollment(Student student, Course course, double grade) {
        this.student = student;
        this.course = course;
        this.grade = grade;
    }

    public Student getStudent() {
        return student;
    }

    public Course getCourse() {
        return course;
    }

    public double getGrade() {
        return grade;
    }

    @Override
    public String toString() {
        return course.getName() + " - Grade: " + grade;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Enrollment)) return false;
        Enrollment e = (Enrollment) o;
        return student.getId() == e.student.getId() && course.getName().equals(e.course.getName());
    }

    @Override
    public int hashCode() {
        return Objects.hash(student.getId(), course.getName());
    }
}
