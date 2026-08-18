package com.mycompany.library;

import java.time.LocalDate;

public class Loan {
    private String loanId;
    private Customer customer;
    private Book book;
    private LocalDate date;
    private String status;

    public Loan(String loanId, Customer customer, Book book) {
        this.loanId = loanId;
        this.customer = customer;
        this.book = book;
        this.date = LocalDate.now();
        this.status = " On ";
    }

    public String getLoanId() {
        return loanId;
    }
    public Customer getCustomer() {
        return customer;
    }
    public Book getBook() {
        return book;
    }
    public LocalDate getDate() {
        return date;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Loan[" + loanId + "] customer=" + customer.getName() + ", book=" + book.getTitle() + ", date=" + date + ", status=" + status;
    }
}
