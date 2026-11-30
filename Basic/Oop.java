package Basic;

class Second {
    public void myMethod() {
        System.out.println("Hello world from class method");
    }
}

public class Oop {

    public static void main(String[] args) {
        Second myObj = new Second();
        myObj.myMethod();

    }
}
