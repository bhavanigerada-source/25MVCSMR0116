package labprograms;

class Book {
    // Instance variables
    int bookId;
    String bookName;
    String author;
    double price;

    //    1.Default Constructor
    Book() {
        bookId = 101;
        bookName = "Unknow";
        author = "Unknow";
        price = 0.0;
    }

    //    2.Parameterized Constructor
    Book(int bookId, String bookName, String author, double price) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.price = 0.0;
    }

    //   3. Overloaded Constructor
    Book(int bookId, String bookName) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = "Not Assigned";
        this.price = 0.0;
    }

    //   4. Overloaded Constructor
    Book(int bookId, String bookName, String author) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.price = 0.0;
    }

    //    Display method
    void display() {
        System.out.println("Book ID:" + bookId);
        System.out.println("Book Name:" + bookName);
        System.out.println("Author:" + author);
        System.out.println("Price :" + price);
        System.out.println("------------------------");
    }

}

public class bookdriver01 {
    public static void main(String[] args) {

// 1.Calling Default Constructor
        Book b1 = new Book();

// 2.Calling Parameterized Constructor
        Book b2 = new Book(102, "Java Programming", "James Gosling", 650.50);

// 3.Calling Overloaded Constructor
        Book b3 = new Book(103, "Python Programming");

//4.Calling Overloaded Constructor
        Book b4 = new Book(104, "Effective Java", "Joshua Bloch");

//  Display all objects
        b1.display();

        b2.display();
        b3.display();
        b4.display();


    }


}
