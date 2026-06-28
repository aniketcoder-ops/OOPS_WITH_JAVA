package AccessModifier;

public class Main {
    public static void main(String[] args) {
        Modify mod=new Modify(34,"Aniket");

        System.out.println(mod.getnums());
        mod.setnums(67);
        System.out.println(mod.getnums());
        System.out.println(mod.name);

    }
}
