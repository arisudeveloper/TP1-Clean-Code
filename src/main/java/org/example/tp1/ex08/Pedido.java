package org.example.tp1.ex08;

public class Pedido {
    private int id;
    private String descricaoPedido;
    private double valorPedido;

    public Pedido(int id, String descricaoPedido, double valorPedido) {
        this.id = id;
        this.descricaoPedido = descricaoPedido;
        this.valorPedido = valorPedido;
    }

    public int getId() {
        return id;
    }
    public void setNewId(int id) {
        this.id = id;
    }
}
