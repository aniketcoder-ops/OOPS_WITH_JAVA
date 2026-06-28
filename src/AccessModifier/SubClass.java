package AccessModifier;

public class SubClass extends Modify{

    public SubClass(int nums, String name) {
        super(nums, name);
    }

    static SubClass sub=new SubClass(56,"Abhishek");

    public static void main(String[] args) {
        System.out.println(sub.name);
    }
}
