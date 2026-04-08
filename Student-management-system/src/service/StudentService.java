package service;
import java.util.*;
import model.*;
public class StudentService {
        ArrayList <Student> students = new ArrayList<>();

        public void addstudent(Student s){
            students.add(s);
            System.out.print("student Created Succesfully");
        }

        public void viewstudent(){
            if(students.isEmpty()){
                System.out.print("no students are there present in database");
                return ;
            }
            for(Student s: students){
                s.display();
            }
        }

        public void searchstudent(int id){
                for(Student s : students){
                    if(s.getId()==id){
                        s.display();
                        return;
                    }
                }
                System.out.print("NO Student found");
        }

        public void deletestudent(int id){
            for(Student s: students){
                if(s.getId()==id){
                    students.remove(s);
                    System.out.print("Student deleted Succcesfully");
                }
            }
            System.out.println("No student found with the Id");
        }
}
