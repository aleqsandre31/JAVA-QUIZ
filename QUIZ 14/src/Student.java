import java.util.ArrayList;

public class Student extends Person {
    private ArrayList<String> enrolledCourses;

    public Student(String name, int id) {
        super(name, id);
        enrolledCourses = new ArrayList<>();
    }

    public void addCourse(String courseName) {
        enrolledCourses.add(courseName);
    }

    public void removeCourse(String courseName) {
        enrolledCourses.remove(courseName);
    }

    public int getCourseCount() {
        return enrolledCourses.size();
    }

    public int getId() {
        return id;
    }

    @Override
    public void displayInfo() {
        System.out.println("Student ID: " + id);
        System.out.println("Student name: " + name);
        System.out.println("Enrolled courses: " + enrolledCourses);
        System.out.println("Number of courses: " + getCourseCount());
        System.out.println();
    }
}