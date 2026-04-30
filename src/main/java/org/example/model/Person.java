package org.example.model;

public class Person {

    private String id;
    private String name;

/**
        * Construtor Protected para ser utilizado por classes filhas, garantindo que o nome seja formatado corretamente.
        * Se não fosse `protected`, as classes filhas não poderiam aceder
        * este construtor diretamente.
 */
    protected Person(String id, String name) {
        this.id = id;
        this.name = formatName(name);
    }

    /**
        * Metodo para formatar o nome, garantido que nao seja nulo ou vazio, e removendo espaços extras.
        * Protected para poder ser acessivel dentro da propria classe e pacote.
     */
    protected String formatName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be null or blank");
        }
        return name.trim();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
