import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int choice;
        do{
System.out.println("1.Add student");
            System.out.println("2.Delete student");
            System.out.println("3.Update student");
            System.out.println("4.View students");
            System.out.println("5.Exit");
            System.out.println("choose: ");
choice = input.nextInt();
input.nextLine();

switch (choice) {
    case 1:
        System.out.println("Enter ID: ");
        int id = input.nextInt();
        input.nextLine();
        System.out.println("Enter NAME: ");
        String name = input.nextLine();
        System.out.println("Enter AGE: ");
        int age = input.nextInt();
        input.nextLine();
        StudentDAO.addStudent(id, name, age);
        break;
    case 2:
        System.out.print("Enter Student ID to delete: ");
        int deleteId = input.nextInt();
        input.nextLine();

        StudentDAO.deleteStudent(deleteId);
break;
    case 3:
        System.out.print("Enter Student ID: ");
        int updateId = input.nextInt();
        input.nextLine();

        System.out.print("Enter New Name: ");
        String newName = input.nextLine();

        System.out.print("Enter New Age: ");
        int newAge = input.nextInt();
        input.nextLine();

        StudentDAO.updateStudent(updateId, newName, newAge);
        break;
    case 4 :
        StudentDAO.viewStudents();
        break;
    case 5:
        System.out.println("Goodbye!");
break;

    default:
        System.out.println("Invalid choice!");

}




}while (choice != 5);
    input.close();


        }
    }

