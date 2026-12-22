package org.example.model;

import org.example.exception.ItemIndisponivelException;

public class Livro extends Item implements Emprestavel{
    public Livro(String name, int year) {
        super(name, year);

    }

    @Override
    public void CalcularMulta(int diasATraso) {
        diasATraso = diasATraso * 2;
    }

    @Override
    public void emprestar() throws ItemIndisponivelException {

    }

    @Override
    public void devolver() {

    }


}
