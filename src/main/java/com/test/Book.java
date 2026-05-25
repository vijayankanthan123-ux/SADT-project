package com.test;

public class Book {
    
    private int id;
    private String title;
    private String author;
    private String genre;
    private String isbn;
    private int year;
    private boolean available;
    private String borrower;
    private String borrowDate;
    private int borrowCount;
    
    // Constructor
    public Book(String title, String author, String genre, String isbn, int year) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty");
        }
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author cannot be empty");
        }
        if (genre == null || genre.trim().isEmpty()) {
            throw new IllegalArgumentException("Genre cannot be empty");
        }
        if (isbn == null || isbn.trim().isEmpty()) {
            throw new IllegalArgumentException("ISBN cannot be empty");
        }
        if (year < 1000 || year > 2100) {
            throw new IllegalArgumentException("Year must be between 1000 and 2100");
        }
        
        this.title = title.trim();
        this.author = author.trim();
        this.genre = genre.trim();
        this.isbn = isbn.trim();
        this.year = year;
        this.available = true;
        this.borrowCount = 0;
    }
    
    // Getters
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getGenre() { return genre; }
    public String getIsbn() { return isbn; }
    public int getYear() { return year; }
    public boolean isAvailable() { return available; }
    public String getBorrower() { return borrower; }
    public String getBorrowDate() { return borrowDate; }
    public int getBorrowCount() { return borrowCount; }
    
    // Setters
    public void setId(int id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setGenre(String genre) { this.genre = genre; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public void setYear(int year) { this.year = year; }
    public void setAvailable(boolean available) { this.available = available; }
    public void setBorrower(String borrower) { this.borrower = borrower; }
    public void setBorrowDate(String borrowDate) { this.borrowDate = borrowDate; }
    
    // Borrow methods
    public void borrow() {
        if (!available) {
            throw new IllegalStateException("Book is already borrowed");
        }
        this.available = false;
        this.borrower = "Unknown";
        this.borrowDate = java.time.LocalDate.now().toString();
        this.borrowCount++;
    }
    
    public void borrow(String borrowerName) {
        if (!available) {
            throw new IllegalStateException("Book is already borrowed");
        }
        this.available = false;
        this.borrower = borrowerName;
        this.borrowDate = java.time.LocalDate.now().toString();
        this.borrowCount++;
    }
    
    public void returnBook() {
        if (available) {
            throw new IllegalStateException("Book is not borrowed");
        }
        this.available = true;
        this.borrower = null;
        this.borrowDate = null;
    }
    
    // Equals and HashCode
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Book book = (Book) obj;
        return isbn.equals(book.isbn);
    }
    
    @Override
    public int hashCode() {
        return isbn.hashCode();
    }
    
    @Override
    public String toString() {
        return "Book{" +
                "title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", isbn='" + isbn + '\'' +
                ", year=" + year +
                ", available=" + available +
                '}';
    }
}