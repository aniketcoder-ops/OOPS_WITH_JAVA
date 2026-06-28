package inheritance;

public class oops_3 {
    double length;
    double width;
    double height;


    oops_3(){
        this.height=-1;
        this.width=-1;
        this.length=-1;
    }

    oops_3(double side){
        this.height=side;
        this.width=side;
        this.length=side;
    }

    oops_3(double length,double height,double width){
        this.height=length;
        this.width=width;
        this.length=height;
    }

    public void display(){
        System.out.println("length:"+length);
        System.out.println("width:"+width);
        System.out.println("height:"+height);
        System.out.println(this.height);
    }


}
