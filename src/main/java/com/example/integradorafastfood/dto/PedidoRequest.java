package com.example.integradorafastfood.dto;

// Clase para recibir los datos cuando se crea un pedido nuevo
// No incluye id ni estado porque esos se generan automaticamente
public class PedidoRequest {

    private String nombreCliente;
    private String descripcion;
    private double monto;

    // Constructor vacio
    public PedidoRequest() {
    }

    // Constructor con parametros
    public PedidoRequest(String nombreCliente, String descripcion, double monto) {
        this.nombreCliente = nombreCliente;
        this.descripcion = descripcion;
        this.monto = monto;
    }

    // Getters y setters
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
}