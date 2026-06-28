package Polymorphism;

public class oops4 {
    int sum(int a,int b){
        System.out.println(a+b);
        return a+b;
    }

    int sum(int a,int b,int c){
        return a+b+c;
    }

    int sum(float a,float b){
        System.out.println(a+b);
        return 0;
    }

    public static void main(String[] args) {
        oops4 obj=new oops4();
        obj.sum(4,5);

    }
}
