package org.example.model;

/**
 * Interface que representa um comportamento/contrato genérico de itens tem de ser implementados caso seja implementado.
 * Implementações desta interface devem definir a lógica para emprestar, devolver
 * e verificar a disponibilidade do item.
 */
public interface Loanable {
    void borrowItem();
    void returnItem();
    boolean isAvailable();
}
