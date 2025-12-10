package com.example.integradorafastfood.datastructures;

import com.example.integradorafastfood.model.Pedido;

public class PedidoQueue {
    private Pedido[] arreglo;
    private int frente;
    private int finalCola;
    private int cantidad;

    //cconstructor por defecto
    public PedidoQueue() {
        this.arreglo = new Pedido[10]; //tamanio
        this.frente = 0;
        this.finalCola = 0;
        this.cantidad = 0;
    }

    // constructor mi con tamanio personalizado
    public PedidoQueue(int tamanio) {
        this.arreglo = new Pedido[tamanio];
        this.frente = 0;
        this.finalCola = 0;
        this.cantidad = 0;
    }
    public void encolar(Pedido pedido) {
        arreglo[finalCola] = pedido;
        finalCola = (finalCola + 1) % arreglo.length;

        cantidad++;
    }

    public Pedido desencolar() {
        if (estaVacia()) {
            return null;
        }

        Pedido pedidoSacado = arreglo[frente];
        arreglo[frente] = null;

        // mueve al frente en forma de circulito
        frente = (frente + 1) % arreglo.length;

        // disminue pq sacamos uno
        cantidad--;
        return pedidoSacado;
    }

    public void eliminarPorId(int id) {
        //arreglo temporal para q no se eliminen mientras se recorre
        Pedido[] nuevoArreglo = new Pedido[arreglo.length];
        int nuevoFinal = 0;
        int nuevaCantidad = 0;
        //cola original en posicion actual
        int posicionActual = frente;

        for (int i = 0; i < cantidad; i++) {
            Pedido pedidoActual = arreglo[posicionActual];

            // id no coincide, copiar el pedido al nuevo arreglo
            if (pedidoActual.getId() != id) {
                nuevoArreglo[nuevoFinal] = pedidoActual;
                nuevoFinal = (nuevoFinal + 1) % nuevoArreglo.length;
                nuevaCantidad++;
            }

            // Avanzar de forma de circulito
            posicionActual = (posicionActual + 1) % arreglo.length;
        }

        //remplazar el arreglo viejo/ nuevo
        this.arreglo = nuevoArreglo;
        this.frente = 0;
        this.finalCola = nuevoFinal;
        this.cantidad = nuevaCantidad;
    }
    public boolean estaVacia() {
        return cantidad == 0;
    }
    public Pedido verPrimero() {
        if (estaVacia()) {
            return null;
        }
        return arreglo[frente];
    }
    //cantidad en la cola
    public int obtenerCantidad() {
        return cantidad;
    }
}