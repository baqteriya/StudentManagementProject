package Manager;

import java.util.Scanner;

public class Main {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        StudentService service=new StudentService();
        while (true){
            System.out.println("\n------StudentManagemrnt---");
            System.out.println("!.Add student");
            System.out.println("2.View All students");
            System.out.println("3.Exit");
            System.out.println("Enter choice:");
            int choice=sc.nextInt();
            switch ((choice)){
                case 1:
                    sc.nextLine();
                    System.out.print("Enter name:");
                    String name=sc.nextLine();
                    System.out.println("Enter roll number:");
                    int roll=sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter course::");
                    String course=sc.nextLine();
                    System.out.print("Enter marks:");
                    double marks=sc.nextDouble();
                    Student s=new Student(name,roll,course,marks);
                    service.addStudent(s);
                    System.out.println("student added successfully!");
                    break;
                case 2:
                    System.out.println("List of students:");
                    service.viewAllStudents();
                    break;
                case 3:
                    System.out.println("Exiting.....");
                    System.exit(0);
                default:
                    System.out.println("invalid choice,try again.");

            }
        }
    }
}
