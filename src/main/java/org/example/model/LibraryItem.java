package org.example.model;

import org.example.exception.ItemUnavailableException;

/**
 * Classe abstrata que representa um item genérico de uma biblioteca.
 * Implementa a interface {@code Loanable}, fornecendo comportamentos padrão para
 * emprestar, devolver e verificar a disponibilidade de um item.
 * Classes concretas que a estendem devem implementar o método {@code getDescricao}.
 */
public abstract class LibraryItem implements Loanable {

    private String id;
    private String title;
    private int publicationYear;
    private boolean available;

    protected LibraryItem(String id, String title, int publicationYear) {
        this.id = id;
        this.title = title;
        this.publicationYear = publicationYear;
        this.available = true; // Por padrão, o item está disponível
    }

    private void validateTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be null or blank");
        }
    }

    protected void changeavailability(boolean available) {
        this.available = available;
    }

    @Override
    public void borrowItem() {
        if (!available) {
            throw new ItemUnavailableException("Item already borrowed");
        }
        changeavailability(false);
    }

    @Override
    public void returnItem() {
        changeavailability(true);
    }

    @Override
    public boolean isAvailable() {
        return available;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public abstract String getDescription();


}
