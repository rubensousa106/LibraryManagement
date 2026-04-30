package org.example.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Loan {

    public static final double FINE_PER_DAY = 0.50 ;

    private User user;
    private LibraryItem item;
    private LocalDate LoanDate;
    private LocalDate deeadline;
    private LocalDate returnDate;


    public Loan(User utilizador, LibraryItem item, LocalDate LoanDate, LocalDate deeadline){
        this.user = user;
        this.item = item;
        this.LoanDate = LoanDate;
        this.deeadline = deeadline;
    }

    public void registerReturn(LocalDate returnDate){
        if (this.returnDate != null) {
            throw new IllegalArgumentException("A Devoluçao já foi registada");

        }
        this.returnDate = returnDate;
        item.returnItem();
    }

    public boolean isLate(){
        return returnDate != null && returnDate.isAfter(deeadline);
    }

    public double calculateFine(){
        if (isLate()){
            return 0.0;
        }
        long delayDays = ChronoUnit.DAYS.between(deeadline, returnDate);
        return delayDays * FINE_PER_DAY;
    }

    public User getUtilizador(){
        return user;
    }

    public LibraryItem getItem(){
        return item;
    }

    public LocalDate getLoanDate(){
        return LoanDate;
    }

    public LocalDate getDeeadline(){
        return deeadline;
    }

    public LocalDate getReturnDate(){
        return returnDate;
    }

}
