public class oops_2_a {
    public static void main(String[] args) {
        //All About static variable.
        human Aniket=new human(19,5000,"Aniket",false);
        human Ayush=new human(20,7000,"Ayush",false);
        System.out.println(Aniket.name);
        System.out.println(Ayush.salary);
        System.out.println(human.population);
        greeting();
        oops_2_a a=new oops_2_a();
        a.fun();

    }
    // you cannot call any non-static method or anything non-static under a static method.
    //because static doesnot require any object to run.But the non-static method are requires
    //object to run.
    static void greeting(){
        System.out.println("hello world");
//        System.out.println(this.name); we cant use 'this' keyword because it basically points
//        to object
    }
    //but you can call a static method or anything static under a non-static method.
    //because static is independent of objects.
    void fun(){
        greeting();
        System.out.println("we are having fun while coding");
    }
    public static class human{
        int age;
        int salary;
        String name;
        boolean married;
        //here population is static variable hence it basically remains same for every class object.
        //hence you should call it by the class name not by the object name.
        static long population;

         human(int age,int salary,String name,boolean married){
            this.age=age;
            this.salary=salary;
            this.name=name;
            this.married=married;
            human.population+=1;
        }


    }

}
