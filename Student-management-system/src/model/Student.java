package model;

public class Student {
   int Id;
   String Name ;
   int Age;

    public Student(int Age, int Id, String Name) {
        this.Age = Age;
        this.Id = Id;
        this.Name = Name;
    }

    public int getId() {
        return Id;
    }

    public String getName() {
        return Name;
    }

    public int getAge() {
        return Age;
    }
   

    public void display(){
        System.out.println("ID =" + Id + " Name : "+ Name + " Age : " + Age );
    }   

    public void setId(int Id){
        this.Id=Id;
    }

    public void setName(String Name) {
        this.Name = Name;
    }

    public void setAge(int Age) {
        this.Age = Age;
    }
}
