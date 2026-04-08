class Student{

    private int marks;
    String Name;
    int  Roll;
    Student(String Name ,  int Roll , int marks){
        this.Name = Name;
        this.Roll= Roll;
        this.marks=marks;
    }

    void setMarks(int marks){
        this.marks=marks;
    }
    int  getMarks(){
        return marks; 
    }

    void display(){
        System.out.print(" StudentName : " + this.Name + "   "+  " Roll  :" + this.Roll +" " + " Marks "+ this.marks ) ;
    }
}

class Task1{
    public static void main(String[] args){
        Student s1 = new Student("NAresh" , 192372152 , 100);
        s1.display();
        s1.setMarks(90);
        s1.display();
    }
}