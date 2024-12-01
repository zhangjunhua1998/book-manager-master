package com.book.manager.dto;

import com.book.manager.entity.Book;

public class BookDto {
    private Book book;

    Integer testInteger;

    public BookDto(Book book, Integer testInteger) {
        this.book = book;
        this.testInteger = testInteger;
    }

    public BookDto() {
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public Integer getTestInteger() {
        return testInteger;
    }

    public void setTestInteger(Integer testInteger) {
        this.testInteger = testInteger;
    }
}
