package Polymorphism;

public class oops4_a {
    public static void main(String[] args) {
        square sqr=new square();
        triangle tri=new triangle();
        circle cir=new circle();

        tri.area();
        sqr.area();
        cir.area();
    }
}

class square{
   void area(){
        System.out.println("The area of square is side*side");
    }
}
class triangle extends square{
    @Override //This is just an annotation which help us to check whether the overriding is done or not
              //if it is not done it basically throws an error.
    void area(){
        System.out.println("The area of triangle is 1/2*h*b");
    }
}
class circle extends square{
    void area(){
        System.out.println("The area of circle is pi*r*r");
    }
}


//Note:-
//The method called depends upon the object even though the reference variable can be of parent class
