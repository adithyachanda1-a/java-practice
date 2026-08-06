import java.util.ArrayList;

public class StudentManager {

    private ArrayList<Student> students = new ArrayList<>();

    // Add Student
    public void addStudent(Student student) {

    if (searchStudent(student.getId()) != null) {
        System.out.println("Student ID already exists!");
        return;
    }

    students.add(student);
    System.out.println("Student added successfully!");
}
    // View Students
    public void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        System.out.printf("%-10s %-20s %-5s%n", "ID", "NAME", "AGE");
System.out.println("------------------------------------------");

for (Student student : students) {
    student.display();
}
    }

    // Search Student
    public Student searchStudent(int id) {

        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }

        return null;
    }

    // Update Student
    public void updateStudent(int id, String name, int age) {

        Student student = searchStudent(id);

        if (student != null) {
            student.setName(name);
            student.setAge(age);
            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Student not found.");
        }
    }

    // Delete Student
    public void deleteStudent(int id) {

        Student student = searchStudent(id);

        if (student != null) {
            students.remove(student);
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student not found.");
        }
    }
}