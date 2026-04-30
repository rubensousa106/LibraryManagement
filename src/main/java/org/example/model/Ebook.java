package org.example.model;

public class Ebook extends Book {
    private double sizeMB;

    public Ebook(String id, String title, int publicationYear, String author, String isbn, double sizeMB){
        super(id, title, publicationYear, author, isbn);
        this.sizeMB = sizeMB;
    }

    @Override
    public String getDescription(){
        return "Ebook : " + getTitle() + " - " + getAuthor() + " - " + sizeMB + "MB";
    }
}
