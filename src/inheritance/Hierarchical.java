package inheritance;

public class Hierarchical {
    int rollno;
    String name;
    int marks;
    int subject;

    public static void main(String[] args) {
        Hei hei2=new Hei(true);
        hei_1 hei3=new hei_1(78);
        System.out.println(hei2.subject);
        System.out.println(hei3.name);
    }

    public Hierarchical(int rollno,String name,int marks,int subject){
        this.rollno=rollno;
        this.name=name;
        this.marks=marks;
        this.subject=subject;
    }

}

class Hei extends Hierarchical{
    boolean passes;

    Hei(boolean passes){
        super(2,"Aniket",67,5);
        this.passes=passes;
    }
}

class hei_1 extends  Hierarchical{
    int percentage;

    hei_1(int percentage){
        super(3,"Rahul",56,6);
        this.percentage=percentage;
    }
}