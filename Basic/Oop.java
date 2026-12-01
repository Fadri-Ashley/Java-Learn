package Basic;

class Second {
    int number;

    public Second(int number) {
        this.number = number;
    }
}

public class Oop {

    public static void main(String[] args) {
        Second myObj = new Second(67);
        System.out.println(myObj.number);
    }
}
