package com.kce.model;

public class Book {

    public int bookId;
    public String title;
    public String author;
    public int copies;
    public int totalBorrowed;

    public Book(int bookId, String title, String author, int copies) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.copies = copies;
        this.totalBorrowed = 0;
    }
}