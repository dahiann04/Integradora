package com.example.integradorafastfood.model;

// Clase que guarda informacion de cada operacion realizada
// Sirve para poder hacer rollback (deshacer operaciones)
public class HistorialOperacion {

    // Tipo de operacion: CREAR, CANCELAR, DESPACHAR
    private String tipoOperacion;

    // Como estaba el pedido ANTES de la operacion
    private Pedido pedidoAntes;

    // Como quedo el pedido DESPUES de la operacion
    private Pedido pedidoDespues;

    // Constructor vacio
    public HistorialOperacion() {
    }

    // Constructor con todos los parametros
    public HistorialOperacion(String tipoOperacion, Pedido pedidoAntes, Pedido pedidoDespues) {
        this.tipoOperacion = tipoOperacion;
        this.pedidoAntes = pedidoAntes;
        this.pedidoDespues = pedidoDespues;
    }

    // Metodos getter y setter para tipoOperacion
    public String getTipoOperacion() {
        return tipoOperacion;
    }

    public void setTipoOperacion(String tipoOperacion) {
        this.tipoOperacion = tipoOperacion;
    }

    // Metodos getter y setter para pedidoAntes
    public Pedido getPedidoAntes() {
        return pedidoAntes;
    }

    public void setPedidoAntes(Pedido pedidoAntes) {
        this.pedidoAntes = pedidoAntes;
    }

    // Metodos getter y setter para pedidoDespues
    public Pedido getPedidoDespues() {
        return pedidoDespues;
    }

    public void setPedidoDespues(Pedido pedidoDespues) {
        this.pedidoDespues = pedidoDespues;
    }
}