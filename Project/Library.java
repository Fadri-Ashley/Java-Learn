package Project;

class Testo {
    String name;
    
    public Testo (String name) {
        this.name = name;
    }

    public void greeting() {
        System.out.println("Hi " + name + ", welcome to library system!");
    }

}

class Library {
    public static void main(String[] args) {
        Testo obj1 = new Testo("Fadri");

        obj1.greeting();
    }
}