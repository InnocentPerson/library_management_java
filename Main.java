// Main.java
// Entry point — runs a full demo of the Library Management System
// This is what you'd show during an interview or demo

public class Main {
    public static void main(String[] args) {
        
        // Create library instance
        Library library = new Library();
        
        System.out.println("========================================");
        System.out.println("   LIBRARY MANAGEMENT SYSTEM - DEMO");
        System.out.println("========================================\n");
        
        // ---- ADD BOOKS ----
        System.out.println("--- Adding Books ---");
        library.addBook("B001", "Clean Code", "Robert Martin", "Programming");
        library.addBook("B002", "The Pragmatic Programmer", "Andrew Hunt", "Programming");
        library.addBook("B003", "Atomic Habits", "James Clear", "Self Help");
        library.addBook("B004", "Deep Work", "Cal Newport", "Self Help");
        library.addBook("B005", "System Design Interview", "Alex Xu", "Programming");
        
        // ---- ADD MEMBERS ----
        System.out.println("\n--- Adding Members ---");
        library.addMember("M001", "Mohit");
        library.addMember("M002", "Raj");
        library.addMember("M003", "Priya");
        library.addMember("M004", "Arjun");
        
        // ---- SHOW ALL BOOKS ----
        library.showAllBooks();
        
        // ---- ISSUE BOOKS ----
        System.out.println("\n--- Issuing Books ---");
        library.issueBook("B001", "M001");   // Mohit gets Clean Code
        library.issueBook("B001", "M002");   // Raj wants same book — goes to waitlist
        library.issueBook("B001", "M003");   // Priya wants same book — goes to waitlist
        library.issueBook("B002", "M002");   // Raj gets Pragmatic Programmer
        library.issueBook("B003", "M004");   // Arjun gets Atomic Habits
        
        // ---- SHOW WAITLIST ----
        library.showWaitlist("B001");
        
        // ---- SHOW MEMBERS ----
        library.showAllMembers();
        
        // ---- SEARCH OPERATIONS ----
        System.out.println("\n--- Search Operations ---");
        library.searchByTitle("code");        // finds Clean Code
        library.searchByAuthor("Cal");        // finds Deep Work
        library.searchByGenre("Self Help");   // finds Atomic Habits and Deep Work
        
        // ---- RETURN BOOK ----
        System.out.println("\n--- Returning Books ---");
        library.returnBook("B001", "M001");  // Mohit returns Clean Code
                                             // Auto-issued to Raj (first in waitlist)
        
        // ---- SHOW MEMBERS AFTER RETURN ----
        library.showAllMembers();
        
        // ---- MOST BORROWED BOOKS ----
        // Issue B001 a few more times to show ranking
        library.returnBook("B001", "M002");  // Raj returns
        library.issueBook("B001", "M001");   // Mohit borrows again
        library.returnBook("B001", "M001");
        library.issueBook("B001", "M004");   // Arjun borrows
        library.returnBook("B001", "M004");
        
        library.showMostBorrowedBooks(3);    // Top 3 most borrowed
        
        // ---- EDGE CASES ----
        System.out.println("\n--- Edge Cases ---");
        library.issueBook("B999", "M001");   // Book doesn't exist
        library.issueBook("B002", "M999");   // Member doesn't exist
        library.addBook("B001", "Duplicate", "Author", "Genre"); // Duplicate book id
        
        System.out.println("\n========================================");
        System.out.println("   DEMO COMPLETE");
        System.out.println("========================================");
    }
}