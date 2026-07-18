// Book.java
// This is the MODEL - represents a single book in the library

public class Book implements Comparable<Book> {
    
    // --- FIELDS ---
    private String bookId;        // Unique ID like "B001"
    private String title;
    private String author;
    private String genre;
    private boolean isAvailable;  // true = on shelf, false = issued
    private int borrowCount;      // how many times this book was borrowed
    
    // --- CONSTRUCTOR ---
    public Book(String bookId, String title, String author, String genre) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.isAvailable = true;   // new book starts as available
        this.borrowCount = 0;      // never borrowed yet
    }
    
    // --- GETTERS ---
    public String getBookId()     { return bookId; }
    public String getTitle()      { return title; }
    public String getAuthor()     { return author; }
    public String getGenre()      { return genre; }
    public boolean isAvailable()  { return isAvailable; }
    public int getBorrowCount()   { return borrowCount; }
    
    // --- SETTERS ---
    public void setAvailable(boolean available) { this.isAvailable = available; }
    
    // Increment borrow count each time book is issued
    public void incrementBorrowCount() { this.borrowCount++; }
    
    // --- compareTo ---
    // This is needed for PriorityQueue (most borrowed books ranking)
    // Higher borrowCount = higher priority
    @Override
    public int compareTo(Book other) {
        return other.borrowCount - this.borrowCount; // descending order
    }
    
    // --- toString ---
    // Used when printing book details
    @Override
    public String toString() {
        return String.format(
            "[%s] '%s' by %s | Genre: %s | Available: %s | Borrowed: %d times",
            bookId, title, author, genre, isAvailable ? "Yes" : "No", borrowCount
        );
    }
}