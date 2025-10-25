package schoolmanagmentsystem1;

import java.util.ArrayList;
import java.util.List;
class School {
    private List<Student> students;
    private List<Teacher> teachers;
    private List<Course> courses;

    public School() {
        students = new ArrayList<>();
        teachers = new ArrayList<>();
        courses = new ArrayList<>();
    }

    public void addStudent(Student s) {
        students.add(s);
    }

    public boolean deleteStudent(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                students.remove(s);
                return true;
            }
        }
        return false;
    }

    public void addTeacher(Teacher t) {
        teachers.add(t);
    }

    public boolean deleteTeacher(int id) {
        for (Teacher t : teachers) {
            if (t.getId() == id) {
                teachers.remove(t);
                return true;
            }
        }
        return false;
    }

    public void addCourse(Course c) {
        courses.add(c);
    }

    public boolean deleteCourse(String name) {
        for (Course c : courses) {
            if (c.getName().equalsIgnoreCase(name)) {
                courses.remove(c);
                return true;
            }
        }
        return false;
    }

    public List<Student> getStudents() {
        return students;
    }

    public List<Teacher> getTeachers() {
        return teachers;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void printReport() {
        System.out.println("\n===== School Report =====");
        for (Student s : students) {
            System.out.println(s);
            for (Enrollment e : s.getEnrollments()) {
                System.out.println("  " + e);
            }
        }

        System.out.println("\n===== Teachers and Courses =====");
        for (Teacher t : teachers) {
            System.out.println(t + " - Department: " + t.getSubject());
            for (Course c : courses) {
                if (c.getTeacher().equals(t)) {
                    System.out.println("  Teaches: " + c.getName());
                }
            }
        }
    } 

    boolean addGrade(int gradeStudentId, String gradeCourseName, double gradeValue) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void viewStudentGrades(int viewGradesStudentId) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
