package org.example.tp1;

import org.example.tp1.ex03.CarrinhoDeCompras;
import org.example.tp1.ex03.Produto;
import org.example.tp1.ex04.Biblioteca;
import org.example.tp1.ex04.Livro;

public class Main {
    public static void main(String[] args) {
        CarrinhoDeCompras carrinho = new CarrinhoDeCompras();
        Biblioteca biblioteca = new Biblioteca();

        Produto p1 = new Produto("notebook", 2000.0, 2);
        Produto p2 = new Produto("mouse", 30.0, 3);
        Produto p3 = new Produto("teclado", 150.0, 1);

        carrinho.adicionarProduto(p1);
        carrinho.adicionarProduto(p2);
        carrinho.adicionarProduto(p3);

        carrinho.calcularTotal();

        Livro livro1 = new Livro("Nárnia", true);
        Livro livro2 = new Livro("A volta ao mundo em 80 dias", true);
        Livro livro3 = new Livro("A biblioteca da meia noite", true);

        biblioteca.adicionarLivro(livro1);
        biblioteca.adicionarLivro(livro2);
        biblioteca.adicionarLivro(livro3);

        biblioteca.emprestarLivro(livro1);
        biblioteca.emprestarLivro(livro1);
        biblioteca.devolverLivro(livro1);
    }
}
