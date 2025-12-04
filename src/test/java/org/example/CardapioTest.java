package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CardapioTest {

    @Test
    void deveRetornarCardapioCompleto() {
        Secao secao1 = new Secao("Entradas");
        Prato prato11 = new Prato("Salada Caesar", 28.00, 350);
        secao1.addItem(prato11);

        Secao secao2 = new Secao("Pratos Principais");
        Prato prato21 = new Prato("Risoto de Funghi", 42.50, 650);
        Prato prato22 = new Prato("Filé ao Molho Gorgonzola", 55.00, 800);
        secao2.addItem(prato21);
        secao2.addItem(prato22);

        Secao secao3 = new Secao("Sobremesas");
        Prato prato31 = new Prato("Pavê de Chocolate", 18.00, 420);
        secao3.addItem(prato31);

        Secao menu = new Secao("Cardápio do Dia");
        menu.addItem(secao1);
        menu.addItem(secao2);
        menu.addItem(secao3);

        Cardapio cardapio = new Cardapio();
        cardapio.setMenu(menu);

        assertEquals("Seção: Cardápio do Dia\n" +
                        "Seção: Entradas\n" +
                        "Prato: Salada Caesar - R$ 28.00 - 350 kcal\n" +
                        "Seção: Pratos Principais\n" +
                        "Prato: Risoto de Funghi - R$ 42.50 - 650 kcal\n" +
                        "Prato: Filé ao Molho Gorgonzola - R$ 55.00 - 800 kcal\n" +
                        "Seção: Sobremesas\n" +
                        "Prato: Pavê de Chocolate - R$ 18.00 - 420 kcal\n",
                cardapio.getMenu());
    }

    @Test
    void deveRetornarExcecaoCardapioSemMenu() {
        try {
            Cardapio cardapio = new Cardapio();
            cardapio.getMenu();
            fail();
        }
        catch (NullPointerException e) {
            assertEquals("Cardápio não definido", e.getMessage());
        }
    }
}
