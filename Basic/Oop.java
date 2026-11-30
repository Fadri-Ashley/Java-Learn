package Basic;

class Second {
    void instanceMethod() {
        System.out.println("This is instance method");
    }

    public void publicMethod() {
        System.out.println("This is public method");
    }

    static void staticMethod() {
        System.out.println("This is static method");
    }
}

public class Oop {

    public static void main(String[] args) {
        Second myObj = new Second();
        myObj.instanceMethod();
        myObj.publicMethod();
        Second.staticMethod();

    }
}
