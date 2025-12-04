package org.example;

public class Cardapio {

    private Item menu;

    public void setMenu(Item menu) {
        this.menu = menu;
    }

    public String getMenu() {
        if (this.menu == null) {
            throw new NullPointerException("Cardápio não definido");
        }
        return this.menu.getDetalhes();
    }
}