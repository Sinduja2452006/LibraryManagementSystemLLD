package com.kce.service;

import com.kce.model.Book;
import com.kce.model.Member;

import java.util.ArrayList;

public class LibraryService {

    ArrayList<Book> books = new ArrayList<>();
    ArrayList<Member> members = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book Added Successfully!");
    }

    public void registerMember(Member member) {
        members.add(member);
        System.out.println("Member Registered Successfully!");
    }

    public void borrowBook(int memberId, int bookId) {

        for (Member m : members) {
            if (m.memberId == memberId) {

                for (Book b : books) {
                    if (b.bookId == bookId && b.copies > 0) {

                        b.copies--;
                        b.totalBorrowed++;
                        m.borrowedBooks.add(bookId);

                        System.out.println("Book Borrowed Successfully!");
                        return;
                    }
                }
            }
        }
        System.out.println("Borrow Failed!");
    }
    public void returnBook(int memberId, int bookId) {

        for (Member m : members) {
            if (m.memberId == memberId && m.borrowedBooks.contains(bookId)) {

                for (Book b : books) {
                    if (b.bookId == bookId) {
                        b.copies++;
                        m.borrowedBooks.remove((Integer) bookId);

                        System.out.println("Book Returned Successfully!");
                        System.out.println("Fine: Rs.0");
                        return;
                    }
                }
            }
        }
        System.out.println("Return Failed!");
    }

    public void searchBook(String keyword) {

        for (Book b : books) {
            if (b.title.toLowerCase().contains(keyword.toLowerCase()) ||
                b.author.toLowerCase().contains(keyword.toLowerCase())) {

                System.out.println("ID: " + b.bookId +
                        ", Title: " + b.title +
                        ", Author: " + b.author +
                        ", Copies: " + b.copies);
            }
        }
    }

    public void memberReport(int memberId) {

        for (Member m : members) {
            if (m.memberId == memberId) {

                System.out.println("Member: " + m.name);
                System.out.println("Borrowed Books: " + m.borrowedBooks);
                System.out.println("Due Date: 7 Days from Borrowing");
                return;
            }
        }
        System.out.println("Member Not Found!");
    }

    public void bookReport(int bookId) {

        for (Book b : books) {
            if (b.bookId == bookId) {

                System.out.println("Title: " + b.title);
                System.out.println("Available Copies: " + b.copies);
                System.out.println("Total Borrowed: " + b.totalBorrowed);
                return;
            }
        }
        System.out.println("Book Not Found!");
    }

    public void topBorrowers() {

        System.out.println("Top Borrowers:");

        for (Member m : members) {
            System.out.println("Member: " + m.name +
                    " | Total Borrowed: " + m.borrowedBooks.size());
        }
    }
}