package com.example.integradorafastfood.dto;

import com.example.integradorafastfood.model.Pedido;

// Clase para enviar la respuesta cuando se devuelve un pedido
// Incluye todos los datos del pedido
public class PedidoResponse {

    private Integer id;
    private String nombreCliente;
    private String descripcion;
    private double monto;
    private String estado;

    // Constructor vacio
    public PedidoResponse() {
    }

    // Constructor con todos los parametros
    public PedidoResponse(Integer id, String nombreCliente, String descripcion, double monto, String estado) {
        this.id = id;
        this.nombreCliente = nombreCliente;
        this.descripcion = descripcion;
        this.monto = monto;
        this.estado = estado;
    }

    // Constructor que crea un Response a partir de un Pedido
    public PedidoResponse(Pedido pedido) {
        this.id = pedido.getId();
        this.nombreCliente = pedido.getNombreCliente();
        this.descripcion = pedido.getDescripcion();
        this.monto = pedido.getMonto();
        this.estado = pedido.getEstado();
    }

    // Getters y setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}