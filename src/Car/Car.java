package Car;

public class Car {
    //Tight coupling issue
    Engine eng = new Engine();

    public void moves(){
        eng.ignite();
        System.out.println("moves in forward direction");
    }

}
