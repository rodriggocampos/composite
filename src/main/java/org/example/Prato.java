package org.example;

import java.util.Locale;

public class Prato extends Item {

    private double preco;
    private int calorias;

    public Prato(String descricao, double preco, int calorias) {
        super(descricao);
        this.preco = preco;
        this.calorias = calorias;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getCalorias() {
        return calorias;
    }

    public void setCalorias(int calorias) {
        this.calorias = calorias;
    }

    @Override
    public String getDetalhes() {
        return "Prato: " + this.getDescricao()
                + " - R$ " + String.format(Locale.US, "%.2f", this.preco)
                + " - " + this.calorias + " kcal\n";
    }
}
