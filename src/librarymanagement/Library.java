package librarymanagement;
import java.util.HashMap;
public class Library {
	HashMap<Integer, Book> books = new HashMap<>();

    public void addBook(int id, String name, String author) {
        Book b = new Book(id, name, author);
        books.put(id, b);
        System.out.println("Book Added Successfully");
    }

    public void viewBooks() {
        for (Book b : books.values()) {
            System.out.println(b.bookId + " " + b.bookName + " " + b.author + " Issued: " + b.isIssued);
        }
    }

    public void issueBook(int id) {
        Book b = books.get(id);
        if (b != null && !b.isIssued) {
            b.isIssued = true;
            System.out.println("Book Issued");
        } else {
            System.out.println("Book Not Available");
        }
    }

    public void returnBook(int id) {
        Book b = books.get(id);
        if (b != null && b.isIssued) {
            b.isIssued = false;
            System.out.println("Book Returned");
        } else {
            System.out.println("Invalid Book ID");
        }
    }
}
