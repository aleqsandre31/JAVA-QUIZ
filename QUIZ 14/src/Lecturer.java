import java.util.ArrayList;

public class Lecturer extends Person {
    private ArrayList<String> teachingCourses;

    public Lecturer(String name, int id) {
        super(name, id);
        teachingCourses = new ArrayList<>();
    }

    public void addCourse(String courseName) {
        teachingCourses.add(courseName);
    }

    @Override
    public void displayInfo() {
        System.out.println("Lecturer ID: " + id);
        System.out.println("Lecturer name: " + name);
        System.out.println("Teaching courses: " + teachingCourses);
        System.out.println();
    }
}