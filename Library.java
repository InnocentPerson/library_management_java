// Library.java
// CORE LOGIC — This is where all DSA data structures are used
// HashMap   → O(1) book and member lookup
// LinkedList → Waitlist queue when book is unavailable (FIFO)
// PriorityQueue → Most borrowed books ranking

import java.util.HashMap;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.ArrayList;
import java.util.List;

public class Library {
    
    // --- DATA STRUCTURES ---
    
    // HashMap: bookId → Book object
    // Why HashMap? O(1) average lookup — faster than ArrayList O(n)
    private HashMap<String, Book> books;
    
    // HashMap: memberId → Member object
    private HashMap<String, Member> members;
    
    // Waitlist: bookId → Queue of memberIds waiting for that book
    // LinkedList implements Queue — FIFO order (first come first served)
    private HashMap<String, Queue<String>> waitlist;
    
    // --- CONSTRUCTOR ---
    public Library() {
        books    = new HashMap<>();
        members  = new HashMap<>();
        waitlist = new HashMap<>();
    }
    
    // ================================================================
    // BOOK OPERATIONS
    // ================================================================
    
    // Add a new book to library
    public void addBook(String bookId, String title, String author, String genre) {
        if (books.containsKey(bookId)) {
            System.out.println("Book ID already exists: " + bookId);
            return;
        }
        books.put(bookId, new Book(bookId, title, author, genre));
        System.out.println("Book added: " + title);
    }
    
    // Remove a book from library
    public void removeBook(String bookId) {
        if (!books.containsKey(bookId)) {
            System.out.println("Book not found: " + bookId);
            return;
        }
        Book book = books.get(bookId);
        if (!book.isAvailable()) {
            System.out.println("Cannot remove — book is currently issued to someone.");
            return;
        }
        books.remove(bookId);
        waitlist.remove(bookId); // remove waitlist too
        System.out.println("Book removed: " + book.getTitle());
    }
    
    // Search book by title (partial match)
    public void searchByTitle(String keyword) {
        System.out.println("\n--- Search Results for: " + keyword + " ---");
        boolean found = false;
        for (Book book : books.values()) {
            if (book.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(book);
                found = true;
            }
        }
        if (!found) System.out.println("No books found.");
    }
    
    // Search book by author
    public void searchByAuthor(String author) {
        System.out.println("\n--- Books by: " + author + " ---");
        boolean found = false;
        for (Book book : books.values()) {
            if (book.getAuthor().toLowerCase().contains(author.toLowerCase())) {
                System.out.println(book);
                found = true;
            }
        }
        if (!found) System.out.println("No books found.");
    }
    
    // Search book by genre
    public void searchByGenre(String genre) {
        System.out.println("\n--- Genre: " + genre + " ---");
        boolean found = false;
        for (Book book : books.values()) {
            if (book.getGenre().toLowerCase().equals(genre.toLowerCase())) {
                System.out.println(book);
                found = true;
            }
        }
        if (!found) System.out.println("No books found.");
    }
    
    // ================================================================
    // MEMBER OPERATIONS
    // ================================================================
    
    // Add a new member
    public void addMember(String memberId, String name) {
        if (members.containsKey(memberId)) {
            System.out.println("Member ID already exists: " + memberId);
            return;
        }
        members.put(memberId, new Member(memberId, name));
        System.out.println("Member added: " + name);
    }
    
    // Remove a member
    public void removeMember(String memberId) {
        if (!members.containsKey(memberId)) {
            System.out.println("Member not found: " + memberId);
            return;
        }
        Member member = members.get(memberId);
        if (member.hasBook()) {
            System.out.println("Cannot remove — member has an issued book. Ask them to return first.");
            return;
        }
        members.remove(memberId);
        System.out.println("Member removed: " + member.getName());
    }
    
    // ================================================================
    // ISSUE AND RETURN OPERATIONS
    // ================================================================
    
    // Issue a book to a member
    public void issueBook(String bookId, String memberId) {
        // Validate book exists
        if (!books.containsKey(bookId)) {
            System.out.println("Book not found: " + bookId);
            return;
        }
        
        // Validate member exists
        if (!members.containsKey(memberId)) {
            System.out.println("Member not found: " + memberId);
            return;
        }
        
        Book book     = books.get(bookId);
        Member member = members.get(memberId);
        
        // Check if member already has a book
        if (member.hasBook()) {
            System.out.println(member.getName() + " already has a book issued. Return it first.");
            return;
        }
        
        // Check if book is available
        if (!book.isAvailable()) {
            // Book not available — add to waitlist
            // getOrDefault: if no waitlist exists for this book, create new LinkedList
            waitlist.putIfAbsent(bookId, new LinkedList<>());
            waitlist.get(bookId).add(memberId);
            System.out.println("Book not available. " + member.getName() + 
                               " added to waitlist. Position: " + waitlist.get(bookId).size());
            return;
        }
        
        // Issue the book
        book.setAvailable(false);
        book.incrementBorrowCount();
        member.issueBook(bookId);
        
        System.out.println("Book issued successfully!");
        System.out.println("  Book   : " + book.getTitle());
        System.out.println("  Member : " + member.getName());
        System.out.println("  Due in : " + Member.MAX_DAYS + " days");
    }
    
    // Return a book from a member
    public void returnBook(String bookId, String memberId) {
        // Validate book and member
        if (!books.containsKey(bookId)) {
            System.out.println("Book not found: " + bookId);
            return;
        }
        if (!members.containsKey(memberId)) {
            System.out.println("Member not found: " + memberId);
            return;
        }
        
        Book book     = books.get(bookId);
        Member member = members.get(memberId);
        
        // Check if this member actually has this book
        if (!member.hasBook() || !member.getBookIssuedId().equals(bookId)) {
            System.out.println("This member does not have this book.");
            return;
        }
        
        // Calculate and show fine before returning
        int fine = member.calculateFine();
        if (fine > 0) {
            System.out.println("Late return! Fine: Rs." + fine);
        } else {
            System.out.println("Returned on time. No fine.");
        }
        
        // Return the book
        member.returnBook();
        
        // Check waitlist — if someone is waiting, issue to them automatically
        if (waitlist.containsKey(bookId) && !waitlist.get(bookId).isEmpty()) {
            // poll() removes and returns the first element — FIFO
            String nextMemberId = waitlist.get(bookId).poll();
            Member nextMember   = members.get(nextMemberId);
            
            if (nextMember != null) {
                book.setAvailable(false);
                book.incrementBorrowCount();
                nextMember.issueBook(bookId);
                System.out.println("Book auto-issued to next in waitlist: " + nextMember.getName());
                return;
            }
        }
        
        // No waitlist — just mark book as available
        book.setAvailable(true);
        System.out.println("Book returned: " + book.getTitle());
    }
    
    // ================================================================
    // DISPLAY OPERATIONS
    // ================================================================
    
    // Show all books
    public void showAllBooks() {
        System.out.println("\n--- All Books ---");
        if (books.isEmpty()) {
            System.out.println("No books in library.");
            return;
        }
        for (Book book : books.values()) {
            System.out.println(book);
        }
    }
    
    // Show all members
    public void showAllMembers() {
        System.out.println("\n--- All Members ---");
        if (members.isEmpty()) {
            System.out.println("No members registered.");
            return;
        }
        for (Member member : members.values()) {
            System.out.println(member);
        }
    }
    
    // Show top N most borrowed books using PriorityQueue
    // This is the DSA-impressive feature
    public void showMostBorrowedBooks(int topN) {
        System.out.println("\n--- Top " + topN + " Most Borrowed Books ---");
        
        if (books.isEmpty()) {
            System.out.println("No books in library.");
            return;
        }
        
        // PriorityQueue with natural ordering from Book.compareTo()
        // Higher borrowCount comes first (max-heap behavior)
        PriorityQueue<Book> pq = new PriorityQueue<>();
        
        // Add all books to priority queue
        for (Book book : books.values()) {
            pq.add(book);
        }
        
        // Poll top N books
        int count = 1;
        while (!pq.isEmpty() && count <= topN) {
            Book book = pq.poll();
            System.out.println(count + ". " + book.getTitle() + 
                               " — borrowed " + book.getBorrowCount() + " times");
            count++;
        }
    }
    
    // Show waitlist for a book
    public void showWaitlist(String bookId) {
        System.out.println("\n--- Waitlist for Book: " + bookId + " ---");
        if (!waitlist.containsKey(bookId) || waitlist.get(bookId).isEmpty()) {
            System.out.println("No one in waitlist.");
            return;
        }
        int position = 1;
        for (String mid : waitlist.get(bookId)) {
            Member m = members.get(mid);
            System.out.println(position + ". " + (m != null ? m.getName() : mid));
            position++;
        }
    }
}