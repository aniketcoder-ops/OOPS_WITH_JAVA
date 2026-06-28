public class oops_1{
    public static void main(String[] args) {
        student Student1=new student(13,"Aniket",67.8f);
        Student1.display();

        student Student2=new student();
        Student2.display();

    }
}
class student{
    int rollno;
    static String name;
    float marks;


    student(int rollno,String name,float marks){
        this.rollno=rollno;
        this.name=name;
        this.marks=marks;
    }


    //constructor overloading
    //when you have the same constructor with the same name but the value
    //of the constructor is different then it is called as the constructor
    //overloading.


    void display(){
        System.out.println("marks: "+marks);
        System.out.println("rollno: "+rollno);
        System.out.println("name: "+name);
    }

    //constructor calling another constructor
    //for that also we can use the 'this' keyword.
    student(){
        this (34,"yuri",78.9f);
    }


}

