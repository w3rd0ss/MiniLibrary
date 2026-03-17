public class Main {
    public static void main(String[] args) {
        System.out.println("=== MiniLibrary System Initialized ===\n");
        Library library = new Library(10);
        Reader alice = new Reader("Alice", "Wonderland", "LIB-007");
        library.addBook(new Book("1984", "George Orwell", 328, true));
        library.addBook(new Book("The Hobbit", "J.R.R. Tolkien", 310, true));
        library.addBook(new Book("Dune", "Frank Herbert", 412, true));
        library.printAvailableBooks();
        System.out.println("Total available: " + library.countAvailableBooks() + "\n");
        System.out.println("--- Borrowing Scenario ---");
        alice.printData();
        library.borrowBook("1984", alice);
        System.out.println("\nState after borrowing:");
        library.printAvailableBooks();
        alice.printData();
        System.out.println("\n--- Returning Scenario ---");
        library.returnBook("1984", alice);
        System.out.println("\nFinal state:");
        library.printAvailableBooks();
        alice.printData();
    }
}
