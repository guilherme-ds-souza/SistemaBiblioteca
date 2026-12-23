package org.example.service;

import org.example.exception.ItemIndisponivelException;
import org.example.model.Livro;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class BibliotecaServiceTest {

    @Test
    public void calcularMulta() {
        Livro livro = new Livro("Habitos Atomicos", 2020);
        int diasAtraso = 3;
        int multa = 6;

        int multaCalculada = livro.CalcularMulta(diasAtraso);
        assertEquals(multa, multaCalculada);
    }

    @Test
    public void livroIndisponivel() throws ItemIndisponivelException {
        Livro livro = new Livro("Habitos Atomicos", 2020);
        livro.emprestar();
        assertThrows(ItemIndisponivelException.class, () -> livro.emprestar());
    }
}
