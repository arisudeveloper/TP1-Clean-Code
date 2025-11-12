package org.example.tp1.ex04;

public class Livro {
    private String titulo;
    private boolean disponibilidade;

    public Livro(String titulo, boolean disponibilidade) {
        this.titulo = titulo;
        this.disponibilidade = disponibilidade;
    }

    public String getNomeLivro() {
        return titulo;
    }

    public boolean getDisponibilidade(){return disponibilidade;}

    public void setDisponibilidade(boolean disponibilidade) {
        this.disponibilidade = disponibilidade;
    }

    @Override
    public String toString() {
        return "Nome do livro: " + titulo;
    }
}
