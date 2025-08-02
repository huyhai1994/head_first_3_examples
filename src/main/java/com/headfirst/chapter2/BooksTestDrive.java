package com.headfirst.chapter2;

import java.util.Arrays;

class Book {
    String title;
    String author;
}

public class BooksTestDrive {
    public static void main(String[] args) {
        Book[] myBooks = new Book[3];
        myBooks[0] = new Book();
        myBooks[1] = new Book();
        myBooks[2] = new Book();

        myBooks[0].title = "a";
        myBooks[1].title = "b";
        myBooks[2].title = "c";

        myBooks[0].author = "a";
        myBooks[1].author = "b";
        myBooks[2].author = "c";

        Arrays.stream(myBooks).forEach(book -> System.out.println(book.title));
    }
}
