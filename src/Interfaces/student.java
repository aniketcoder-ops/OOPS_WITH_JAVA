package Interfaces;

public class student implements college,Course,internship{

    @Override
    public void course() {
        System.out.println("I am doing a external course");
    }

    @Override
    public void java() {
        System.out.println("I am learning java.");
    }

    @Override
    public void springBoot() {
        System.out.println("Learning spring boot");
    }

    @Override
    public void Daa() {
        System.out.println("learning advance dsa");
    }

    @Override
    public void OOSD() {
        System.out.println("learning c++");
    }

    @Override
    public void DBMS() {
        System.out.println("learning database");
    }

    @Override
    public void WEBTEC() {
        System.out.println("learning node.js and react");

    }

    @Override
    public void payment() {
        System.out.println("17000");
    }
}
