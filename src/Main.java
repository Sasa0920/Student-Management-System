public class Main {
    public static void main(String[] args) {
    StudentController controller = new StudentController();
    controller.run();

    System.out.println("student details displayed successfully.feature branch");
    }
}
//DRY : One place to find student by ID
//    private static Student findStudent(ArrayList<Student> students,int id){
//        for(Student student:students){
//            if(student.getRegNo()==id){
//                return student;
//            }
//        }
//        return null;
//    }

//KISS : Use one method for one responsibility
//    private static void addStudent(ArrayList<Student> students,Scanner sc){
//        try{
//            System.out.print("Enter the Student ID : ");
//            int id = sc.nextInt();
//            sc.nextLine();
//
//            System.out.print("Enter the name : ");
//            String name = sc.nextLine();
//
//            System.out.print("Enter the age : ");
//            int age = sc.nextInt();
//
//            System.out.print("Enter the GPA : ");
//            double gpa = sc.nextDouble();
//
//            Student student = new Student(id,name,age,gpa);
//            students.add(student);
//            System.out.println("Student added successfully...");
//            student.displayInformation();
//        } catch (Exception e) {
//            System.out.println("Error : "+e);
//            sc.nextLine(); //clear buffer
//        }


//    private static void updateStudent(ArrayList<Student> students,Scanner sc){
//        try{
//            System.out.print("Enter the student ID : ");
//            int id = sc.nextInt();
//            sc.nextLine();
//
//            Student student=findStudent(students,id);
//            if(student==null){
//                System.out.println("No student with that id");
//            }
//
//            else{
//                System.out.println("1. Change the student name");
//                System.out.println("2. Change the age");
//                System.out.println("3. Change the gpa");
//
//                System.out.print("Select an option : ");
//                int option  = sc.nextInt();
//
//
//                switch (option) {
//                    case 1:
//                        System.out.print("Enter the new name : ");
//                        sc.nextLine();
//                        student.setName(sc.nextLine());
//                        break;
//                    case 2:
//                        System.out.print("Enter the new age : ");
//                        sc.nextLine();
//                        student.setAge(sc.nextInt());
//                        break;
//                    case 3:
//                        System.out.print("Enter the new gpa : ");
//                        sc.nextLine();
//                        student.setGpa(sc.nextDouble());
//                        break;
//                    default:
//                        System.out.println("Invalid option");
//                }
//                System.out.println("Student Updated Successfully.");
//            }
//        }
//        catch (Exception e){
//            System.out.println("Error : "+e);
//            sc.nextLine();
//        }
//    }
//    private static void viewStudent(ArrayList<Student>students){
//        if(students.isEmpty()){
//            System.out.println("No students in the system.");
//        }
//        else{
//            for(Student student:students){
//                student.displayInformation();
//                System.out.println();
//            }
//        }
//    }
//    private static void deleteStudent(ArrayList<Student> students,Scanner sc){
//        try{
//            System.out.print("Enter the student ID :");
//            int id = sc.nextInt();
//            sc.nextLine();
//
//            Student student = findStudent(students,id);
//            if(student==null){
//                System.out.println("No student with that id");
//
//            }
//            else{
//                students.remove(student);
//                System.out.println("Student deleted successfully");
//            }
//
//        }
//        catch (Exception e){
//            System.out.println("Error : "+e);
//        }
//    }

