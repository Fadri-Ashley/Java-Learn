package Basic;

class Second {
    int number;
    String name;

    public Second(String name) {
        this(15, name);
    }

    public Second(int number, String name) {
        this.number = number;
        this.name = name;
    }

    public void showInfo() {
        System.out.println(number + " " + name);
    }

}

public class Oop {

    public static void main(String[] args) {
        Second myObj1 = new Second(135, "Riho");
        Second myObj2 = new Second("Andi");
        
        myObj1.showInfo();
        myObj2.showInfo();

    }
}
