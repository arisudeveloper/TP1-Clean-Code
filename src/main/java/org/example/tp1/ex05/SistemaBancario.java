package org.example.tp1.ex05;

public class SistemaBancario {
    public static void main(String[] args) {
        ContaService contaService = new ContaService();

        Conta conta1 = new Conta("Alice");
        Conta conta2 = new Conta("Alexia");

        contaService.criarConta(conta1);
        contaService.criarConta(conta2);

        System.out.println("Saldo inicial: ");
        System.out.println(conta1.getTitular() + ": " + conta1.getSaldoInicial());
        System.out.println(conta2.getTitular() + ": " + conta2.getSaldoInicial());

        contaService.transferirSaldo(conta1, conta2, 100);

        System.out.println(conta1.getTitular() + ": " + conta1.getSaldoInicial());
        System.out.println(conta2.getTitular() + ": " + conta2.getSaldoInicial());
    }
}
