package org.example.tp1.ex05;

public class Conta {
    private static final double SALDO = 100.0;
    private String titular;
    private double saldoInicial;

    public Conta(String titular){
        this.titular = titular;
        this.saldoInicial = SALDO;
    }

    public String getTitular(){
        return titular;
    }

    public double getSaldoInicial(){
        return saldoInicial;
    }

    public void setSaldoInicial(double saldoInicial) {
        this.saldoInicial = saldoInicial;
    }
}
