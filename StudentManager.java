import java.util.ArrayList;
import java.util.Comparator;

public class StudentManager {

    private ArrayList<Student> students;


    // Constructor - load data
    public StudentManager() {
        students = FileManager.loadStudents();
    }


    // Add Student
    public void addStudent(Student student) {

        if (searchStudent(student.getId()) != null) {
            System.out.println("Student ID already exists!");
            return;
        }

        students.add(student);
        FileManager.saveStudents(students);

        System.out.println("Student added successfully!");
    }



    // View Students
    public void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }


        System.out.printf("%-10s %-20s %-5s%n",
                "ID", "NAME", "AGE");

        System.out.println("------------------------------------------");


        for (Student student : students) {
            student.display();
        }
    }



    // Search by ID
    public Student searchStudent(int id) {

        for (Student student : students) {

            if (student.getId() == id) {
                return student;
            }
        }

        return null;
    }



    // Search by Name
    public void searchByName(String name) {

        boolean found = false;


        for (Student student : students) {

            if (student.getName()
                    .equalsIgnoreCase(name)) {

                student.display();
                found = true;
            }
        }


        if (!found) {
            System.out.println("Student not found.");
        }
    }



    // Update Student
    public void updateStudent(int id, String name, int age) {

        Student student = searchStudent(id);


        if (student != null) {

            student.setName(name);
            student.setAge(age);

            FileManager.saveStudents(students);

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

            FileManager.saveStudents(students);

            System.out.println("Student deleted successfully!");

        } else {

            System.out.println("Student not found.");
        }
    }



    // Sort Students by Name
    public void sortStudents() {

        students.sort(
            Comparator.comparing(Student::getName)
        );

        System.out.println("Students sorted by name.");
    }



    // Total Students
    public int totalStudents() {

        return students.size();
    }
}