import java.util.ArrayList;

public class StudentService {

    private ArrayList<Student> studentList = new ArrayList<>();

    public void addStudent(Student student) {

        // Duplicate ID check
        for (Student s : studentList) {
            if (s.getId() == student.getId()) {
                System.out.println("Student with this ID already exists!");
                return;
            }
        }

        studentList.add(student);
        System.out.println("Student added successfully!");
    }

    public void viewStudents() {
        if (studentList.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student s : studentList) {
            s.display();
        }
    }

    public void deleteStudent(int id) {
        boolean removed = studentList.removeIf(s -> s.getId() == id);

        if (removed) {
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student with given ID not found.");
        }
    }

    public void searchStudent(int id) {
        for (Student s : studentList) {
            if (s.getId() == id) {
                s.display();
                return;
            }
        }
        System.out.println("Student not found.");
    }

    public void updateStudent(int id, String name, int age, String course) {
        for (Student s : studentList) {
            if (s.getId() == id) {
                s.setName(name);
                s.setAge(age);
                s.setCourse(course);
                System.out.println("Student updated successfully!");
                return;
            }
        }
        System.out.println("Student not found.");
    }
}