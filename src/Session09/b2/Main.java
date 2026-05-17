package Session09.b2;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Book> books = new ArrayList<>(3);
        Book b1 = new Book("Java", "James", 100);
        Book b2 = new Book("Python", "Guido", 120);
        Book b3 = new Book("C++", "Brjarne", 150);
        books.add(b1);
        books.add(b2);
        books.add(b3);
        System.out.println("----- LIST OF BOOKS -----");
        for (Book b: books){
            b.printInfo();
        }
    }
}
