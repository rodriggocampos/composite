package org.example;

import java.util.ArrayList;
import java.util.List;
public class Secao extends Item {

    private List<Item> itens;

    public Secao(String descricao) {
        super(descricao);
        this.itens = new ArrayList<>();
    }

    public void addItem(Item item) {
        this.itens.add(item);
    }

    @Override
    public String getDetalhes() {
        String saida = "";
        saida = "Seção: " + this.getDescricao() + "\n";
        for (Item item : itens) {
            saida += item.getDetalhes();
        }
        return saida;
    }
}
