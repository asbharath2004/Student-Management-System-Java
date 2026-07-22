package service;

import java.util.*;
import model.Student;

public class StudentService {
    private ArrayList<Student> students=new ArrayList<>();

    public void addStudent(Student student){
        students.add(student);
    }
    public void viewStudent(){
        if (students.isEmpty()){
            System.out.println("No students found.");
            return;
        }
        for(int i=0;i<students.size();i++){
            System.out.println(students.get(i));
        }
    }

    public Student searchStudent(int id){
        for(Student student:students){
            if(student.getId()==id){
                return student;
            }
        }
        return null;
    }

    public boolean updateStudent(int id,String name,int age,String department,double cgpa){
        Student student=searchStudent(id);
        if(student==null){
            return false;
        }
        student.setName(name);
        student.setAge(age);
        student.setDepartment(department);
        student.setCgpa(cgpa);
        return  true;
    }

    public boolean deleteStudent(int id){
        Student student=searchStudent(id);
        if(student==null){
            return false;
        }
        students.remove(student);
        return true;
    }
}
