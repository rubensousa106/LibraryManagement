package model;


import org.example.model.Book;
import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Classe de teste para verificar funcionalidades relacionadas à classe Book.
 * Esta classe utiliza a framework de testes para validar o comportamento esperado
 * de métodos e funcionalidades específicas da classe Book.
 */
class BookTest {

    @Test
    void deveCriarLivroComTituloCorrecto(){
        Book book = new Book(
                "1",
                "Java POO",
                2026,
                "Ruben Sousa",
                "123456789"
        );

        assertEquals("Java POO", book.getTitle());  //verifica que devolve exactamente "Java POO" no titulo.
        assertEquals("Ruben Sousa", book.getAuthor());
        assertEquals("123456789", book.getIsbn());
        assertEquals(2026, book.getPublicationYear());
    }


}
