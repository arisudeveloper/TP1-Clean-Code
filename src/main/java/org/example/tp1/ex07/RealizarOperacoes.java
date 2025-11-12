package org.example.tp1.ex07;

public class RealizarOperacoes {
    public static void main(String[] args) {
        ContaBancaria contaBancaria = new ContaBancaria("Alice Santos");
        try {
            contaBancaria.depositar(0);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        try {
            contaBancaria.depositar(100);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        try {
            contaBancaria.sacar(3000);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }

    }
}
