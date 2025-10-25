package schoolmanagmentsystem1;

import java.util.Scanner;
//import java.io.FileWriter;
//import java.io.IOException;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        School school = new School();
     
        boolean running = true;

        while (running) {
            System.out.println("\n==== School Management Menu ====");
            System.out.println("1. Add Student");
            System.out.println("2. Delete Student");
            System.out.println("3. Add Teacher");
            System.out.println("4. Delete Teacher");
            System.out.println("5. Add Course");
            System.out.println("6. Delete Course");
            System.out.println("7. Add Grade");
            System.out.println("8. View All Students");
            System.out.println("9. View All Teachers");
            System.out.println("10. View All Courses");
            System.out.println("11. Print Full Report");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter student name: ");
                    String studentName = scanner.nextLine();
                    System.out.print("Enter student ID: ");
                    int studentId = scanner.nextInt();
                    scanner.nextLine();
                    school.addStudent(new Student(studentName, studentId));
                    System.out.println("Student added.");
                    break;

                case 2:
                    System.out.print("Enter student ID to delete: ");
                    int deleteStudentId = scanner.nextInt();
                    scanner.nextLine();
                    if (school.deleteStudent(deleteStudentId)) {
                        System.out.println("Student deleted.");
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter teacher name: ");
                    String teacherName = scanner.nextLine();
                    System.out.print("Enter teacher ID: ");
                    int teacherId = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter subject: ");
                    String subject = scanner.nextLine();
                    school.addTeacher(new Teacher(teacherName, teacherId, subject));
                    System.out.println("Teacher added.");
                    break;

                case 4:
                    System.out.print("Enter teacher ID to delete: ");
                    int deleteTeacherId = scanner.nextInt();
                    scanner.nextLine();
                    if (school.deleteTeacher(deleteTeacherId)) {
                        System.out.println("Teacher deleted.");
                    } else {
                        System.out.println("Teacher not found.");
                    }
                    break;

                case 5:
                    System.out.print("Enter course name: ");
                    String courseName = scanner.nextLine();
                    System.out.print("Enter teacher ID for the course: ");
                    int courseTeacherId = scanner.nextInt();
                    scanner.nextLine();
                    Teacher teacherForCourse = null;
                    for (Teacher t : school.getTeachers()) {
                        if (t.getId() == courseTeacherId) {
                            teacherForCourse = t;
                            break;
                        }
                    }
                    if (teacherForCourse != null) {
                        school.addCourse(new Course(courseName, teacherForCourse));
                        System.out.println("Course added.");
                    } else {
                        System.out.println("Teacher not found. Cannot add course.");
                    }
                    break;

                case 6:
                    System.out.print("Enter course name to delete: ");
                    String deleteCourseName = scanner.nextLine();
                    if (school.deleteCourse(deleteCourseName)) {
                        System.out.println("Course deleted.");
                    } else {
                        System.out.println("Course not found.");
                    }
                    break;

                case 7:
                   System.out.print("Enter student ID: ");
                    int gradeStudentId = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter course name: ");
                    String gradeCourseName = scanner.nextLine();
                    System.out.print("Enter grade: ");
                    double gradeValue = scanner.nextDouble();
                    scanner.nextLine();
                    
                    Student targetStudent = null;
                    Course targetCourse = null;
                    
                    for (Student s : school.getStudents()) {
                        if (s.getId() == gradeStudentId) {
                            targetStudent = s;
                            break;
                        }
                    }
                    
                    for (Course c : school.getCourses()) {
                        if (c.getName().equalsIgnoreCase(gradeCourseName)) {
                            targetCourse = c;
                            break;
                        }
                    }
                    
                    if (targetStudent != null && targetCourse != null) {
                        try {
                            targetStudent.addEnrollment(new Enrollment(targetStudent, targetCourse, gradeValue));
                            System.out.println("Grade added successfully.");
                        } catch (EnrollmentException e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                    } else {
                        System.out.println("Student or course not found.");
                    }
                    break;


                case 8:
                    System.out.println("\nAll Students:");
                    for (Student s : school.getStudents()) {
                        System.out.println(s);
                    }
                    break;

                case 9:
                    System.out.println("\nAll Teachers:");
                    for (Teacher t : school.getTeachers()) {
                        System.out.println(t);
                    }
                    break;

                case 10:
                    System.out.println("\nAll Courses:");
                    for (Course c : school.getCourses()) {
                        System.out.println(c);
                    }
                    break;

                
                    

                case 11:
                    school.printReport();
                    break;

                case 0:
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }

        scanner.close();
    }
}

