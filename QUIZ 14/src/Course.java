import java.util.ArrayList;

public class Course {
    private String courseName;
    private Lecturer lecturer;
    private ArrayList<Student> students;

    public Course(String courseName, Lecturer lecturer) {
        this.courseName = courseName;
        this.lecturer = lecturer;
        students = new ArrayList<>();
        lecturer.addCourse(courseName);
    }

    public void addStudent(Student student) {
        students.add(student);
        student.addCourse(courseName);
    }

    public void removeStudent(Student student) {
        students.remove(student);
        student.removeCourse(courseName);
    }

    public void displayCourseInfo() {
        System.out.println("Course name: " + courseName);
        System.out.println("Lecturer:");
        lecturer.displayInfo();

        System.out.println("Students in this course:");
        for (Student student : students) {
            student.displayInfo();
        }

        System.out.println("----------------------------");
    }
}