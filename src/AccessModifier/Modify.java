package AccessModifier;

public class Modify {
    private int nums;
    protected static String name;
    int[] arr;

    public Modify(int nums,String name){
        this.nums=nums;
        this.name=name;
        this.arr=new int[nums];
    }

    //Getter:-can be used to access private variables.
   public int getnums(){
        return nums;
    }

    //Setter:-can be used to set the value of private variables.
    public void setnums(int nums){
        this.nums=nums;
    }


}
