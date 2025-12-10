package com.example.integradorafastfood.datastructures;

import com.example.integradorafastfood.model.Pedido;

public class Node {
    private Pedido pedido;
    private Node siguiente;

    public Node(Pedido pedido) {
        this.pedido = pedido;
        this.siguiente = null;
    }

    public Pedido getPedido() {
        return pedido;
    }
    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }
    public Node getSiguiente() {
        return siguiente;
    }
    public void setSiguiente(Node siguiente) {
        this.siguiente = siguiente;
    }
}