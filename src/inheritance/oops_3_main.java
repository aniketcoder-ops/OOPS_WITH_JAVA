package inheritance;

public class oops_3_main extends oops_3{
   double weight;
    public oops_3_main(double weight){
        this.weight=weight;
    }
    public oops_3_main(){
        this.weight=-1;
    }
    public static void  main(String[] args) {

        //if the object is made up of the parent class then the object
        //can only access the method of the parent class but will not
        //be able to access the method and variables of child class


        //but if the object is of the child class then it can access both
        //from the itself and as well as the parent class

       oops_3 box=new oops_3();
       oops_3_main box1= new oops_3_main();
       oops_3_main box2=new oops_3_main(23);

       System.out.println(box1.weight);
        System.out.println(box2.weight);
        System.out.println(box2.length);

       box.display();
       opps_3_main_a box7=new opps_3_main_a();
        System.out.println(box7.length);
        System.out.println(box7.weight);


//       System.out.println(box1.length);
//       System.out.println(box.length);
//       box.display();
    }
}
class opps_3_main_a extends oops_3_main{
    int price;

    public opps_3_main_a(int price){
        this.price=price;
    }
    public opps_3_main_a(){
        this.price=100;
    }
}
