package Project;
import java.util.ArrayList;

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
    String code;
    String title;
    String writer;
    int year;
    boolean isAvailable;

    public Book(String title, String writer) {
        this.title = title;
        this.writer = writer;
    }

}

class Member {
    String id;
    String name;
    String contact;

}

class LibrarySystem {
    public static void main(String[] args) {

        ArrayList<Book> books = new ArrayList<>();

        Book book1 = new Book("The Pale Blue Dot", "Carl Sagan");
        Book book2 = new Book("Atomic Habits", "James Clear");

        books.add(book1);
        books.add(book2);

        System.out.println(books.get(0));
    }
}