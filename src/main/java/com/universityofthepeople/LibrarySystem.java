package com.universityofthepeople;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class Book {
    String title;
    String author;
    int quantity;

    Book(String title, String author, int quantity) {
        this.title = title;
        this.author = author;
        this.quantity = quantity;
    }
}

public class LibrarySystem {
    private static final Map<String, Book> library = new HashMap<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            System.out.println("\n--- Library Menu ---");
            System.out.println("1. Add Books");
            System.out.println("2. Borrow Books");
            System.out.println("3. Return Books");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number between 1 and 4.");
                continue;
            }

            switch (choice) {
                case 1:
                    addBooks();
                    break;
                case 2:
                    borrowBooks();
                    break;
                case 3:
                    returnBooks();
                    break;
                case 4:
                    running = false;
                    System.out.println("Exiting the system. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select between 1 and 4.");
            }
        }
    }

    private static void addBooks() {
        System.out.print("Enter book title: ");
        String title = scanner.nextLine().trim();

        System.out.print("Enter author: ");
        String author = scanner.nextLine().trim();

        System.out.print("Enter quantity: ");
        int quantity;
        try {
            quantity = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid quantity. Please enter a valid number.");
            return;
        }

        if (library.containsKey(title)) {
            Book existingBook = library.get(title);
            existingBook.quantity += quantity;
            System.out.println("Updated quantity of \"" + title + "\". Total now: " + existingBook.quantity);
        } else {
            library.put(title, new Book(title, author, quantity));
            System.out.println("Added new book \"" + title + "\" by " + author + " with quantity " + quantity);
        }
    }

    private static void borrowBooks() {
        System.out.print("Enter book title to borrow: ");
        String title = scanner.nextLine().trim();

        if (!library.containsKey(title)) {
            System.out.println("Book not found in library.");
            return;
        }

        System.out.print("Enter number of books to borrow: ");
        int borrowQty;
        try {
            borrowQty = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number. Please enter a valid quantity.");
            return;
        }

        Book book = library.get(title);
        if (book.quantity >= borrowQty) {
            book.quantity -= borrowQty;
            System.out.println("Successfully borrowed " + borrowQty + " copy/copies of \"" + title + "\".");
        } else {
            System.out.println("Not enough copies available. Current stock: " + book.quantity);
        }
    }

    private static void returnBooks() {
        System.out.print("Enter book title to return: ");
        String title = scanner.nextLine().trim();

        if (!library.containsKey(title)) {
            System.out.println("This book does not belong to the library system.");
            return;
        }

        System.out.print("Enter number of books to return: ");
        int returnQty;
        try {
            returnQty = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number. Please enter a valid quantity.");
            return;
        }

        Book book = library.get(title);
        book.quantity += returnQty;
        System.out.println("Successfully returned " + returnQty + " copy/copies of \"" + title + "\". Total now: " + book.quantity);
    }
}