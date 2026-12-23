package org.example.model;

import org.example.exception.ItemIndisponivelException;

public class Livro extends Item implements Emprestavel{
   private boolean disponivel = true;
    public Livro(String name, int year) {
        super(name, year);

    }

    @Override
    public int CalcularMulta(int diasATraso) {
       return diasATraso = diasATraso * 2;
    }

    @Override
    public void emprestar() throws ItemIndisponivelException {
        if(!disponivel){
            throw new ItemIndisponivelException("livro indisponivel");
        } else {
            disponivel = false;
        }
    }

    @Override
    public void devolver() {
        disponivel = true;
    }


}
