// Member.java
// Represents a library member (student)

import java.time.LocalDate;

public class Member {
    
    // --- FIELDS ---
    private String memberId;       // Unique ID like "M001"
    private String name;
    private String bookIssuedId;   // which book they currently have (null if none)
    private LocalDate issueDate;   // when they borrowed the book
    
    // Fine per day after due date
    public static final int FINE_PER_DAY = 5;    // Rs 5 per day
    public static final int MAX_DAYS = 14;        // 14 days borrowing limit
    
    // --- CONSTRUCTOR ---
    public Member(String memberId, String name) {
        this.memberId = memberId;
        this.name = name;
        this.bookIssuedId = null;   // no book issued yet
        this.issueDate = null;
    }
    
    // --- GETTERS ---
    public String getMemberId()    { return memberId; }
    public String getName()        { return name; }
    public String getBookIssuedId(){ return bookIssuedId; }
    public LocalDate getIssueDate(){ return issueDate; }
    public boolean hasBook()       { return bookIssuedId != null; }
    
    // --- Issue a book to this member ---
    public void issueBook(String bookId) {
        this.bookIssuedId = bookId;
        this.issueDate = LocalDate.now();
    }
    
    // --- Return the book ---
    public void returnBook() {
        this.bookIssuedId = null;
        this.issueDate = null;
    }
    
    // --- Calculate fine ---
    // Fine = extra days beyond limit × FINE_PER_DAY
    public int calculateFine() {
        if (issueDate == null) return 0;
        
        long daysHeld = java.time.temporal.ChronoUnit.DAYS.between(issueDate, LocalDate.now());
        
        if (daysHeld > MAX_DAYS) {
            return (int)(daysHeld - MAX_DAYS) * FINE_PER_DAY;
        }
        return 0; // no fine if returned within limit
    }
    
    // --- toString ---
    @Override
    public String toString() {
        if (hasBook()) {
            return String.format(
                "[%s] %s | Currently has book: %s | Issued on: %s | Fine: Rs.%d",
                memberId, name, bookIssuedId, issueDate, calculateFine()
            );
        }
        return String.format("[%s] %s | No book issued", memberId, name);
    }
}