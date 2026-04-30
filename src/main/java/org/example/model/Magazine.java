package org.example.model;

public class Magazine extends LibraryItem {
    private int edition;

    public Magazine(String id, String title, int publicationYear, int edition){
        super(id, title, publicationYear);
        this.edition = edition;
    }

    @Override
    public String getDescription(){
        return "Magazine : " + getTitle() + " - Edition " + edition;
    }

}
