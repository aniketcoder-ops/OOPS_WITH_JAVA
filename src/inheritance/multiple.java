package inheritance;

public class multiple {
    int n;

    public multiple(){
        this.n=5;
    }
}
class multiple_1 extends multiple{
    int n;


    public multiple_1(){
        this.n=10;
    }
}
//Not allowed in java.Because if the both the parent class have the same variable then the child class can get confused
//to get variable from which parent class
//hence the java donot support the multiple inheritance and will throw an error when you try to do it.

//you cannot do something as follow:-
//class pluse extends multiple_1,multiple{
//
//}



class mul extends multiple_1{
    public static void main(String[] args) {
        mul multi =new mul();
        System.out.println(multi.n);
    }
}


