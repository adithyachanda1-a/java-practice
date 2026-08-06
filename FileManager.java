import java.io.*;
import java.util.ArrayList;

public class FileManager {

    private static final String FILE_NAME = "students.txt";


    // Save students to file
    public static void saveStudents(ArrayList<Student> students) {

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(FILE_NAME))) {


            for (Student student : students) {

                writer.write(
                        student.getId() + "," +
                        student.getName() + "," +
                        student.getAge()
                );

                writer.newLine();
            }


        } catch (IOException e) {

            System.out.println("Error saving data: " + e.getMessage());

        }
    }



    // Load students from file
    public static ArrayList<Student> loadStudents() {

        ArrayList<Student> students = new ArrayList<>();


        try (BufferedReader reader = new BufferedReader(
                new FileReader(FILE_NAME))) {


            String line;


            while ((line = reader.readLine()) != null) {


                String data[] = line.split(",");


                int id = Integer.parseInt(data[0]);
                String name = data[1];
                int age = Integer.parseInt(data[2]);


                students.add(
                        new Student(id, name, age)
                );
            }


        } catch (FileNotFoundException e) {

            // First run, file doesn't exist
            System.out.println("No previous data found.");


        } catch (Exception e) {

            System.out.println("Error loading data.");

        }


        return students;
    }
}