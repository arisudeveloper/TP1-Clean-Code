package org.example.tp1.ex03;

import java.util.ArrayList;

public class CarrinhoDeCompras {
    private ArrayList<Produto> produtos = new ArrayList<>();

    public void adicionarProduto(Produto p) {
        produtos.add(p);
    }

    public void calcularTotal() {
        double total = 0;
        for (Produto p : produtos) {
            total += p.getPreco() * p.getQtd();
        }
        System.out.println("Total da compra: R$ " + total);
    }
}