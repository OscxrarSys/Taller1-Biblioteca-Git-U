package com.mycompany.library;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static ArrayList<Customer> customers = new ArrayList<>();
    static ArrayList<Book> books = new ArrayList<>();
    static ArrayList<Loan> loans = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int option;
        do {
            showMenu();
            option = readInt("Chosse an option ");
            switch (option) {
                case 1 -> createCustomer();
                case 2 -> listCustomers();
                case 3 -> findCustomer();
                case 4 -> updateCustomer();
                case 5 -> deleteCustomer();
                case 6 -> createBook();
                case 7 -> listBooks();
                case 8 -> findBook();
                case 9 -> updateBook();
                case 10 -> deleteBook();
                case 11 -> createLoan();
                case 12 -> registerReturn();
                case 13 -> listActiveLoans();
                case 0 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid option.");
            }
        } while (option != 0);
        sc.close();
    }

    private static void createBook() {
    }

    static void showMenu() {
        System.out.println("""
                -- Library System --
                 1. Create customer
                 2. List customers
                 3. Find customer
                 4. Update customer
                 5. Delete customer
                 6. Create book
                 7. List books
                 8. Find book
                 9. Update book
                 10. Delete book
                 11. Register loan
                 12. Register return
                 13. List active loans
                 0. Exit
                """);
    }

    // for customer

    static void createCustomer(){
        String id = readText("Id: ");
        String name = readText("Name: ");
        String phone = readText("Phone: ");
        String email = readText("Email: ");
        customers.add(new Customer(id, name, phone, email));
        System.out.println("Customer created.");
    }
    static void listCustomers(){
        if (customers.isEmpty()){
            System.out.println(" No customers registered ");
            return;
        }
        for (Customer c : customers) System.out.println(c);
    }
    static Customer findCustomerById(String id){
        for ( Customer c : customers) {
            if (c.getId().equals(id)) return c;
        }
        return null;
    }
    static void findCustomer() {
        String id = readText(" Id to search ");
        Customer c = findCustomerById(id);
        System.out.println(c != null ? c : " Customer not found. ");
    }
    static void updateCustomer() {
        String id = readText("ID to update: ");
        Customer c = findCustomerById(id);
        if (c == null) { System.out.println("Customer not found."); return; }
        c.setName(readText("New name: "));
        c.setPhone(readText("New phone: "));
        c.setEmail(readText("New email: "));
        System.out.println("Customer updated.");
    }
    static void deleteCustomer() {
        String id = readText("ID to delete: ");
        Customer c = findCustomerById(id);
        if (c == null) { System.out.println("Customer not found."); return; }
        customers.remove(c);
        System.out.println("Customer deleted.");
    }

    // for the book class
    static void crateBook(){
        String code = readText("Code: ");
        String title = readText("Title: ");
        String year = readText(" Publication year: ");
        String author = readText(" Author: ");
        books.add(new Book(code, title, year, author));
        System.out.println(" Book crated ");

    }
    static void listBooks(){
        if (books.isEmpty()){
            System.out.println(" No books registered ");
            return;
        }
        for (Book b : books) System.out.println(b);
    }
    static Book findBookByCode(String code) {
        for (Book b : books) {
            if (b.getCode().equals(code)) return b;
        }
        return null;
    }
    static void findBook(){
        String code = readText(" Code to search : ");
        Book b = findBookByCode(code);
        System.out.println(b != null ? b : " Book not found ");
    }
    static void updateBook() {
        String code = readText("Code to update: ");
        Book b = findBookByCode(code);
        if (b == null) { System.out.println("Book not found."); return; }
        b.setTitle(readText("New title: "));
        b.setPublicationYear(readText("New year: "));
        b.setAuthor(readText("New author: "));
        System.out.println("Book updated.");
    }
    static void deleteBook(){
        String code = readText(" Code to delete: ");
        Book b = findBookByCode(code);
        if (b == null){
            System.out.println(" Book not found ");
            return;
        }
        books.remove(b);
        System.out.println( " Book delete ");
    }

    // for the loan class
    static void createLoan() {
        String customerId = readText(" Customer Id : ");
        Customer c = findCustomerById(customerId);
        if (c == null) {
            System.out.println("Customer not found ");
            return;
        }
        String bookCode = readText(" Book code: ");
        Book b = findBookByCode(bookCode);
        if (b == null){
            System.out.println(" book not found ");
            return;
        }
        if (!b.isAvailable()){
            System.out.println(" The book is not available");
            return;
        }
        String loanId = readText(" Loan Id : ");
        Loan loan = new Loan(loanId, c, b);
        loans.add(loan);
        b.setAvailable(false);
        System.out.println("Loan registered ");
    }

    static void registerReturn() {
        String loanId = readText("Loan id to return: ");
        for (Loan loan : loans) {
            if (loan.getLoanId().equals(loanId) && loan.getStatus().equals("ACTIVE")) {
                loan.setStatus("RETURNED");
                loan.getBook().setAvailable(true);
                System.out.println("Return registered.");
                return;
            }
        }
        System.out.println(" Active loan not found ");
    }
    static void listActiveLoans() {
        boolean found = false;
        for (Loan loan : loans) {
            if (loan.getStatus().equals("ACTIVE")) {
                System.out.println(loan);
                found = true;
            }
        }
        if (!found) System.out.println("No active loans.");
    }

    // the utilities

    static String readText(String message) {
        System.out.print(message);
        return sc.nextLine();
    }

    static int readInt(String message) {
        System.out.print(message);
        while (!sc.hasNextInt()) {
            sc.next();
            System.out.print("Enter a valid number: ");
        }
        int value = sc.nextInt();
        sc.nextLine(); 
        return value;
    }
}