import java.util.Scanner;

public class StudentController {
    private final StudentService service = new StudentService();
    private final Scanner sc = new Scanner(System.in);


    private void printMenu() {
        System.out.println("1. Add Student");
        System.out.println("2. Update Student");
        System.out.println("3. View Students");
        System.out.println("4. Delete Student");
        System.out.println("5. Exit");

        System.out.print("Choose an option : ");
    }

    private void addStudentUI() {
        try {
            System.out.print("Enter the Student ID : ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter the name : ");
            String name = sc.nextLine();

            System.out.print("Enter the age : ");
            int age = sc.nextInt();

            System.out.print("Enter the GPA : ");
            double gpa = sc.nextDouble();

            Student student = new Student(id, name, age, gpa);
            service.addStudent(student);
            System.out.println("Student added successfully...");
            student.displayInformation();
        } catch (Exception e) {
            System.out.println("Error : " + e);
            sc.nextLine(); //clear buffer
        }
    }

    private void updateStudentUI() {
        try {
            System.out.print("Enter the student ID : ");
            int id = sc.nextInt();
            sc.nextLine();

            Student student = service.findStudent(id);
            if (student == null) {
                System.out.println("No student with that id");
            } else {
                System.out.println("1. Change the student name");
                System.out.println("2. Change the age");
                System.out.println("3. Change the gpa");

                System.out.print("Select an option : ");
                int option = sc.nextInt();
                sc.nextLine();

                boolean updated =  false;

                switch (option) {
                    case 1:
                        System.out.print("Enter the new name : ");
                        updated = service.updateStudent(id,sc.nextLine(),null,null);
                        break;
                    case 2:
                        System.out.print("Enter the new age : ");
                        updated = service.updateStudent(id,null, sc.nextInt(), null);
                        break;
                    case 3:
                        System.out.print("Enter the new gpa : ");
                        updated = service.updateStudent(id,null,null, sc.nextDouble());
                        break;
                    default:
                        System.out.println("Invalid option");
                }
                if(updated){
                    System.out.println("Student Updated Successfully.");
                }
            }
        } catch (Exception e) {
            System.out.println("Error : " + e);
            sc.nextLine();
        }
    }

    private void viewStudentUI() {
        if (service.viewAllStudents().isEmpty()) {
            System.out.println("No students in the system.");
        } else {
            for (Student student : service.viewAllStudents()) {
                student.displayInformation();
                System.out.println();
            }
        }
    }

    private void deleteStudentUI() {
        try {
            System.out.print("Enter the student ID :");
            int id = sc.nextInt();
            sc.nextLine();

            boolean deleted = service.deleteStudent(id);
            if (deleted) {
                System.out.println("Student deleted successfully");

            } else {
                System.out.println("No student with that id");
            }

        } catch (Exception e) {
            System.out.println("Error : " + e);
        }

    }

    public void run() {
        System.out.println("Student Management System");

        while (true) {
            printMenu();
            int optionNumber = sc.nextInt();
            sc.nextLine();

            switch (optionNumber) {
                case 1 -> addStudentUI();
                case 2 -> updateStudentUI();
                case 3 -> viewStudentUI();
                case 4 -> deleteStudentUI();
                case 5 -> {
                    System.out.println("Thank you...Exiting");
                    System.exit(0);
                }
                default -> System.out.println("Please enter a correct option number.");
            }

        }

    }
}
