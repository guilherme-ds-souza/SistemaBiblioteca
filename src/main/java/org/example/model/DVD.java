package org.example.model;

public class DVD extends Item implements Emprestavel{
    public DVD(String name, int year) {
        super(name, year);

    }

    @Override
    public int CalcularMulta(int diasATraso) {
       return diasATraso = diasATraso * 4;
    }

    @Override
    public void emprestar() {

    }

    @Override
    public void devolver() {

    }
}
