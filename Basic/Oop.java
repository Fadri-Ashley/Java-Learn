package Basic;

class Second {
    int x = 67;
    String name = "Fadri Asliarga";
}

public class Oop {

    public static void main(String[] args) {
        Second myObj = new Second();
        System.out.println(myObj.x);
        System.out.println(myObj.name);
        myObj.name = "John Smith";
        System.out.println(myObj.name);

    }
}
