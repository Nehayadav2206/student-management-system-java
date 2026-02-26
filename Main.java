import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentService service = new StudentService();

        while (true) {
            try {

                System.out.println("\n===== Student Management System =====");
                System.out.println("1. Add Student");
                System.out.println("2. View Students");
                System.out.println("3. Delete Student");
                System.out.println("4. Search Student");
                System.out.println("5. Update Student");
                System.out.println("6. Exit");

                System.out.print("Enter choice: ");
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        System.out.print("Enter ID: ");
                        int id = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Age: ");
                        int age = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter Course: ");
                        String course = sc.nextLine();

                        service.addStudent(new Student(id, name, age, course));
                        break;

                    case 2:
                        service.viewStudents();
                        break;

                    case 3:
                        System.out.print("Enter ID to delete: ");
                        int deleteId = Integer.parseInt(sc.nextLine());
                        service.deleteStudent(deleteId);
                        break;

                    case 4:
                        System.out.print("Enter ID to search: ");
                        int searchId = Integer.parseInt(sc.nextLine());
                        service.searchStudent(searchId);
                        break;

                    case 5:
                        System.out.print("Enter ID to update: ");
                        int updateId = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter New Name: ");
                        String newName = sc.nextLine();

                        System.out.print("Enter New Age: ");
                        int newAge = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter New Course: ");
                        String newCourse = sc.nextLine();

                        service.updateStudent(updateId, newName, newAge, newCourse);
                        break;

                    case 6:
                        System.out.println("Exiting... Thank you!");
                        System.exit(0);

                    default:
                        System.out.println("Invalid choice! Please try again.");
                }

            } catch (Exception e) {
                System.out.println("Invalid input! Please enter correct values.");
            }
        }
    }
}