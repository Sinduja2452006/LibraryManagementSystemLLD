package com.kce.model;

import java.util.ArrayList;

public class Member {

    public int memberId;
    public String name;
    public ArrayList<Integer> borrowedBooks;

    public Member(int memberId, String name) {
        this.memberId = memberId;
        this.name = name;
        borrowedBooks = new ArrayList<>();
    }
}