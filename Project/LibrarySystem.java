package Project;

class Testo {
    String name;

    public Testo(String name) {
        this.name = name;
    }

    public void greeting() {
        System.out.println("Hi " + name + ", welcome to library system!");
    }

}

class Book {
    String id;
    String title;
    String writer;
    boolean isAvailable;

    public Book(String title, String writer) {
        this.title = title;
        this.writer = writer;
    }

}

class Member {
    String memberId;
    String name;
    String address;

}

class LibrarySystem {
    public static void main(String[] args) {
        Testo obj1 = new Testo("Fadri");

        obj1.greeting();
    }
}