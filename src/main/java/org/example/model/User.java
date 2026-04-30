package org.example.model;

public class User extends Person {

    private int userNumber;

    /**
     * Construtor público da classe `Utilizador`.
     * Inicializa o id, o nome e o número do utilizador.
     */
    public User(String id, String nome, int userNumber) {
        super(id, nome);
        this.userNumber = userNumber;
    }

    /**
     * Metodo para obter o numero de utilizador
     */
    public int getUserNumber(){
        return userNumber;
    }
}
