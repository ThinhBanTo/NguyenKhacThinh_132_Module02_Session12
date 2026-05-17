package Session09.b2;

public class Book {
    //
    private String title;
    private String author;
    private double price;
    //
    Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }
    //
    public void printInfo() {
        System.out.println("Title: "+this.title);
        System.out.println("Author: "+this.author);
        System.out.printf("Price: %.1f VNĐ\n",this.price);
        System.out.println();
    }
}
