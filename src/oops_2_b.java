public class oops_2_b{
    public static void main(String[] args) {
       inner.student Aniket =new inner.student("ANIKET");
        inner.student Rahul =new inner.student("RAHUL");
        System.out.println(Aniket.name);
        System.out.println(Rahul.name);
    }
    //the outer class cannot be static but the internal class can be static.
    //making the class static only make it independent from the outer class object
    //but the variable and method inside the static class can have their own object and instances.
    public class inner{
        static class student{
            String name;
            public student(String name){
                this.name=name;
            }
        }
    }
}