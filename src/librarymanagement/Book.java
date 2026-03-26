package librarymanagement;

class Book {
	 int bookId;
	    String bookName;
	    String author;
	    boolean isIssued;

	    Book(int bookId, String bookName, String author) {
	        this.bookId = bookId;
	        this.bookName = bookName;
	        this.author = author;
	        this.isIssued = false;
}
