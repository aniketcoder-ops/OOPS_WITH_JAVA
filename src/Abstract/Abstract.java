package Abstract;

public abstract class Abstract {
    abstract void run();
    abstract void speed();


    //NOTE:- WE CANNOT CREATE THE OBJECT FOR A ABSTRACT CLASS BECAUSE THE METHODS IN THE ABSTRACT CLASS DOSENT HAVE
    //A BODY DEFINED HENCE THERE IS NO LOGICAL SENSE TO CREATE AN OBJECT FOR THAT CLASS.

    static void run1(){
        System.out.println("I am running 1.");
    }

    void nfs(){
        System.out.println("Need for speed most wanted.");
    }
}
