package org.example.tp1.ex05;

import java.util.ArrayList;
import java.util.List;

public class ContaService {
    private List<Conta> contas = new ArrayList<>();

    public void criarConta(Conta conta){
        contas.add(conta);
    }

    public void transferirSaldo(Conta origem, Conta destino,  double valor){
        if (origem.getSaldoInicial() >= valor) {
            origem.setSaldoInicial(origem.getSaldoInicial() - valor);
            destino.setSaldoInicial(destino.getSaldoInicial() + valor);
            System.out.println("Transferência realizada com sucesso.");
        } else {
            System.out.println("Erro na transferência.");
    }
    }
}
