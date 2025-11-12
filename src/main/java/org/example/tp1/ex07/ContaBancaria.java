package org.example.tp1.ex07;

public class ContaBancaria {
    private String titular;
    private double saldo;
    private static final double SALDO_FIXO = 2000.0;

    public ContaBancaria(String titular
    ) {
        this.titular = titular;
        this.saldo = SALDO_FIXO;
    }
    public void depositar(double valor) {
        if (valor <= 0){
            throw new IllegalArgumentException("não é possivel fazer depósitos negativos");
        }
        saldo += valor;
        System.out.println("Um depósito no valor de: " + valor + " foi realizado com sucesso.");
    }
    public void sacar(double valor) {
        if (valor > saldo){
            throw new IllegalArgumentException("Não é possivel realizar saques superiores ao valor do saldo");
        }
        saldo -= valor;
        System.out.println("Saque realizado com sucesso.");
    }
    public double getSaldo() {
        return saldo;
    }
}
