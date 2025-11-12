package org.example.tp1.ex04;
import java.util.ArrayList;

public class Biblioteca {
    private ArrayList<Livro> livros = new ArrayList<>();

    public void adicionarLivro(Livro livro){
        livro.setDisponibilidade(true);
        livros.add(livro);
    }

    public void emprestarLivro(Livro livro) {
        for (int i = 0; i < livros.size(); i++) {
            if (livros.get(i).getNomeLivro().equals(livro.getNomeLivro()) && livros.get(i).getDisponibilidade()) {

                livros.get(i).setDisponibilidade(false);
                System.out.println("Livro emprestado: " + livros.get(i).getNomeLivro());
                return;
            }
        }
        System.out.println("Livro não disponível.");
    }

    public void devolverLivro(Livro livro) {
        for (int i = 0; i < livros.size(); i++) {
            if (livros.get(i).getNomeLivro().equals(livro.getNomeLivro()) && !livros.get(i).getDisponibilidade()) {

                livros.get(i).setDisponibilidade(true);
                System.out.println("Livro devolvido: " + livros.get(i).getNomeLivro());
                return;
            }
        }
        System.out.println("Livro não encontrado.");
    }
}