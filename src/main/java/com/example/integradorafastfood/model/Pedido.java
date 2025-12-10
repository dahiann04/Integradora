package com.example.integradorafastfood.model;

// Clase que representa un pedido de comida
public class Pedido {

    // Atributos del pedido
    private Integer id;              // Identificador unico del pedido
    private String nombreCliente;    // Nombre de quien hace el pedido
    private String descripcion;      // Descripcion de lo que pidio
    private double monto;            // Precio total del pedido
    private String estado;           // Estado actual: REGISTRADO, DESPACHADO, CANCELADO

    // Constructor vacio (lo pide Spring para crear objetos)
    public Pedido() {
    }

    // Constructor con todos los parametros
    public Pedido(Integer id, String nombreCliente, String descripcion, double monto, String estado) {
        this.id = id;
        this.nombreCliente = nombreCliente;
        this.descripcion = descripcion;
        this.monto = monto;
        this.estado = estado;
    }

    // Metodos getter y setter para id
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    // Metodos getter y setter para nombreCliente
    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    // Metodos getter y setter para descripcion
    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    // Metodos getter y setter para monto
    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    // Metodos getter y setter para estado
    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}