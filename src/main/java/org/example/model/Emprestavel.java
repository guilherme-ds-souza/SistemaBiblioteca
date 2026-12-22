package org.example.model;

import org.example.exception.ItemIndisponivelException;

public interface Emprestavel {

    void emprestar() throws ItemIndisponivelException;
    void devolver();


}
