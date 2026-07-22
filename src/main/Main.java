package main;

import model.Student;
import service.StudentService;
import java.util.*;

public class Main {

    public static void main(String[] args) {
        StudentService service=new StudentService();
        Scanner sc=new Scanner(System.in);

        while(true){
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            int choice=sc.nextInt();
            System.out.print("Enter your choice: ");
            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine(); // Consume newline

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Department: ");
                    String department = sc.nextLine();

                    System.out.print("Enter CGPA: ");
                    double cgpa = sc.nextDouble();
                    Student student=new Student(id,name,age,department,cgpa);
                   service.addStudent(student);
                   System.out.print("Student Added Successfully!");
                    break;

                case 2:
                    service.viewStudent();
                    break;

                case 3:
                    System.out.print("Enter Students ID: ");
                    int id1=sc.nextInt();
                    if(service.searchStudent(id1)!=null){
                    System.out.println(service.searchStudent(id1));}
                    else{
                        System.out.println("Student not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter ID: ");
                    int id2 = sc.nextInt();
                    sc.nextLine(); // Consume newline

                    System.out.print("Enter Name: ");
                    String name1 = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age1 = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Department: ");
                    String department1 = sc.nextLine();

                    System.out.print("Enter CGPA: ");
                    double cgpa1 = sc.nextDouble();

                    boolean updated = service.updateStudent(id2,name1,age1,department1,cgpa1);
                    if(updated){
                        System.out.println("Student Updated Successfully.");
                    }
                    else{
                        System.out.println("Student not found");
                    }
                    break;

                case 5:
                    int id3=sc.nextInt();
                    boolean deleted= service.deleteStudent(id3);
                    if(deleted){
                        System.out.println("Student Deleted Successfully.");
                    }
                    else{
                        System.out.println("Student not found");
                    }
                    break;

                case 6:
                    System.out.println("Thank You!");
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }

}