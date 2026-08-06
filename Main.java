import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentManager manager = new StudentManager();


        while (true) {

            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Search Student by Name");
            System.out.println("5. Update Student");
            System.out.println("6. Delete Student");
            System.out.println("7. Total Students");
            System.out.println("8. Sort Students by Name");
            System.out.println("9. Exit");


            System.out.print("Enter choice: ");


            try {

                int choice = sc.nextInt();


                switch (choice) {


                    case 1:

                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();

                        sc.nextLine();

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Age: ");
                        int age = sc.nextInt();


                        manager.addStudent(
                                new Student(id, name, age)
                        );

                        break;



                    case 2:

                        manager.viewStudents();

                        break;



                    case 3:

                        System.out.print("Enter Student ID: ");
                        int searchId = sc.nextInt();


                        Student student =
                                manager.searchStudent(searchId);


                        if (student != null) {
                            student.display();
                        } else {
                            System.out.println("Student not found.");
                        }

                        break;



                    case 4:

                        sc.nextLine();

                        System.out.print("Enter Student Name: ");
                        String searchName = sc.nextLine();


                        manager.searchByName(searchName);

                        break;



                    case 5:

                        System.out.print("Enter Student ID: ");
                        int updateId = sc.nextInt();

                        sc.nextLine();

                        System.out.print("Enter New Name: ");
                        String newName = sc.nextLine();


                        System.out.print("Enter New Age: ");
                        int newAge = sc.nextInt();


                        manager.updateStudent(
                                updateId,
                                newName,
                                newAge
                        );

                        break;



                    case 6:

                        System.out.print("Enter Student ID: ");
                        int deleteId = sc.nextInt();


                        manager.deleteStudent(deleteId);

                        break;



                    case 7:

                        System.out.println(
                                "Total Students: "
                                + manager.totalStudents()
                        );

                        break;



                    case 8:

                        manager.sortStudents();

                        break;



                    case 9:

                        System.out.println("Thank you!");

                        sc.close();

                        return;



                    default:

                        System.out.println("Invalid choice!");

                }


            } catch (Exception e) {

                System.out.println("Invalid input! Enter numbers only.");

                sc.nextLine();
            }
        }
    }
}