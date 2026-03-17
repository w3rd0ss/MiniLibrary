public class Library {
    private Book[] books;
    private int bookCount;
    public Library(int capacity) {
        books = new Book[capacity];
        bookCount = 0;
    }
    public void addBook(Book book) {
        if (bookCount < books.length) {
            books[bookCount] = book;
            bookCount++;
        } else {
            System.out.println("Library is full! Cannot add more books.");
        }
    }
    public void printAvailableBooks() {
        System.out.println("Available books:");
        for (int i = 0; i < bookCount; i++) {
            if (books[i].isAvailable()) {
                books[i].printInfo();
            }
        }
    }
    public Book findBookByTitle(String title) {
        for (int i = 0; i < bookCount; i++) {
            if (books[i].getTitle().equals(title)) {
                return books[i];
            }
        }
        return null;
    }
    public int countAvailableBooks() {
        int count = 0;
        for (int i = 0; i < bookCount; i++) {
            if (books[i].isAvailable()) {
                count++;
            }
        }
        return count;
    }
}
public void borrowBook(String title, Reader reader) {
    Book book = findBookByTitle(title);
    if (book != null && book.isAvailable()) {
        book.borrow();
        reader.increaseBorrowedCount();
        System.out.println("Success! Reader borrowed the book: " + title);
    } else {
        System.out.println("Sorry, the book '" + title + "' is not available.");
    }
}
public void returnBook(String title, Reader reader) {
    Book book = findBookByTitle(title);
    if (book != null && !book.isAvailable()) {
        book.returnBook();
        reader.decreaseBorrowedCount();
        System.out.println("Success! Reader returned the book: " + title);
    } else {
        System.out.println("Error returning the book '" + title + "'.");
    }
}