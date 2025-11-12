package org.example.tp1.ex10;

public class Servico {

    public void processar(String dado) {
        if (dado == null){
            throw new IllegalArgumentException("não pode haver dados nulos");
        }
        System.out.println("Processando: " + dado.toUpperCase());
    }
}