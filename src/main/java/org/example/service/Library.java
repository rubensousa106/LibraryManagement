package org.example.service;

import org.example.model.Loan;
import org.example.model.LibraryItem;
import org.example.model.User;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<LibraryItem> itens = new ArrayList<>();
    private List<User> users = new ArrayList<>();
    private List<Loan> loans = new ArrayList<>();

    public void addItem(LibraryItem item){
        itens.add(item);
    }

    public void registerUser(User user){
        users.add(user);
    }

    public Loan listAvailableItems(User user, LibraryItem item, LocalDate loanDate, LocalDate deadline){
        item.borrowItem();
        Loan loan = new Loan(user, item, loanDate, deadline);
        loans.add(loan);
        return loan;
    }

    public List<LibraryItem> listAvailableItems() {
        return itens.stream()
                .filter(LibraryItem::isAvailable)
                .toList();
    }

}
