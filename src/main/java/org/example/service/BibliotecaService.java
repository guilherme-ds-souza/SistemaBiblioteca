package org.example.service;

import org.example.model.Item;

import java.util.*;

public class BibliotecaService {

    private final List<Item> itens = new ArrayList<>();

    public void adicionarItem(Item item) {
        itens.add(item);
    }

    public void removerItem(Item item) {
        itens.remove(item);

    }

    public List<Item> listarItens(){
        return List.copyOf(itens);
    }

    private final Map<Integer, Item> itensPorCodigo = new HashMap<>();

    public Item buscarPorCodigo(int codigo) {
        return itensPorCodigo.get(codigo);
    }

    private final Set<String> usuarios = new LinkedHashSet<>();
    public void adicionarUsuario(String usuario) {
        usuarios.add(usuario);
    }
}
