package org.example;

import org.example.model.*;
import org.example.service.Library;

import java.time.LocalDate;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

        public static void main(String[] args) {

            System.out.println("=== Library Management System ===");

            // Create library
            Library library = new Library();

            // Create users
            User u1 = new User("U1", "Ruben Sousa", 1001);
            User u2 = new User("U2", "Ana Silva", 1002);

            library.registerUser(u1);
            library.registerUser(u2);

            // Create items (polymorphism)
            LibraryItem book = new Book("L1", "Java OOP", 2025, "Author X", "1234567890123");
            LibraryItem magazine = new Magazine("R1", "Tech Monthly", 2024, 10);
            LibraryItem ebook = new Ebook("E1", "Spring Boot Guide", 2025, "Author Y", "9999999999999", 5.5);

            library.addItem(book);
            library.addItem(magazine);
            library.addItem(ebook);

            // List available items
            System.out.println("\n--- Available items ---");
            library.listAvailableItems()
                    .forEach(item -> System.out.println(item.getDescription()));

            // Borrow item
            System.out.println("\n--- Borrowing book ---");
            Loan loan = library.listAvailableItems(
                    u1,
                    book,
                    LocalDate.of(2026, 4, 1),
                    LocalDate.of(2026, 4, 10)
            );

            System.out.println("Book borrowed by: " + u1.getName());

            // Try to borrow same book (should fail)
            try {
                library.listAvailableItems(
                        u2,
                        book,
                        LocalDate.now(),
                        LocalDate.now().plusDays(7)
                );
            } catch (Exception e) {
                System.out.println("Error borrowing item: " + e.getMessage());
            }

            // List available items after borrowing
            System.out.println("\n--- Available items after borrowing ---");
            library.listAvailableItems()
                    .forEach(item -> System.out.println(item.getDescription()));

            // Return with delay
            System.out.println("\n--- Returning book with delay ---");
            loan.registerReturn(LocalDate.of(2026, 4, 13));

            System.out.println("Is overdue? " + loan.isLate());
            System.out.println("Fine: " + loan.calculateFine() + "€");

            // Check availability after return
            System.out.println("\n--- Available items after return ---");
            library.listAvailableItems()
                    .forEach(item -> System.out.println(item.getDescription()));

            System.out.println("\n=== End of execution ===");
        }
}
