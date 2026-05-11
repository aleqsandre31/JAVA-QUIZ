import java.util.HashMap;

public class Main {
    public static void main(String[] args) {

        HashMap<Integer, Student> studentsMap = new HashMap<>();
        HashMap<String, Course> coursesMap = new HashMap<>();

        Student student1 = new Student("Nino Beridze", 101);
        Student student2 = new Student("Giorgi Kapanadze", 102);
        Student student3 = new Student("Ana Maisuradze", 103);

        Lecturer lecturer1 = new Lecturer("Mariam Abashidze", 201);
        Lecturer lecturer2 = new Lecturer("Davit Chikovani", 202);

        Course course1 = new Course("Java Programming", lecturer1);
        Course course2 = new Course("Database Systems", lecturer2);

        studentsMap.put(student1.getId(), student1);
        studentsMap.put(student2.getId(), student2);
        studentsMap.put(student3.getId(), student3);

        coursesMap.put("Java Programming", course1);
        coursesMap.put("Database Systems", course2);

        course1.addStudent(student1);
        course1.addStudent(student2);

        course2.addStudent(student2);
        course2.addStudent(student3);

        System.out.println("Course information:");
        course1.displayCourseInfo();
        course2.displayCourseInfo();

        System.out.println("All students:");
        for (Student student : studentsMap.values()) {
            student.displayInfo();
        }

        System.out.println("Search student by ID:");
        Student foundStudent = studentsMap.get(102);

        if (foundStudent != null) {
            foundStudent.displayInfo();
        } else {
            System.out.println("Student not found.");
        }

        System.out.println("Removing student from Java Programming course:");
        course1.removeStudent(student2);
        course1.displayCourseInfo();
    }
}