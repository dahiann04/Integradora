package com.example.integradorafastfood.datastructures;

import com.example.integradorafastfood.model.Pedido;

// Lista simplemente enlazada para guardar pedidos
public class SinglyLinkedList {

    // El primer nodo de la lista
    private Node cabeza;

    // Constructor: crea una lista vacia
    public SinglyLinkedList() {
        this.cabeza = null;
    }

    // Agregar un pedido al final de la lista
    public void agregar(Pedido pedido) {
        // Crear un nuevo nodo con el pedido
        Node nuevoNodo = new Node(pedido);

        // Si la lista esta vacia, el nuevo nodo es la cabeza
        if (cabeza == null) {
            cabeza = nuevoNodo;
            return;
        }

        // Si no esta vacia, recorrer hasta el ultimo nodo
        Node actual = cabeza;
        while (actual.getSiguiente() != null) {
            actual = actual.getSiguiente();
        }

        // Agregar el nuevo nodo al final
        actual.setSiguiente(nuevoNodo);
    }

    // Buscar un pedido por su id
    public Pedido buscarPorId(int id) {
        // Empezar desde la cabeza
        Node actual = cabeza;

        // Recorrer toda la lista
        while (actual != null) {
            // Si encontramos el id, devolver el pedido
            if (actual.getPedido().getId() == id) {
                return actual.getPedido();
            }
            // Pasar al siguiente nodo
            actual = actual.getSiguiente();
        }

        // Si no se encontro, devolver null
        return null;
    }

    // Eliminar un pedido por su id
    public boolean eliminarPorId(int id) {
        // Si la lista esta vacia, no hay nada que eliminar
        if (cabeza == null) {
            return false;
        }

        // Si el pedido a eliminar esta en la cabeza
        if (cabeza.getPedido().getId() == id) {
            cabeza = cabeza.getSiguiente();
            return true;
        }

        // Buscar el nodo anterior al que queremos eliminar
        Node actual = cabeza;
        while (actual.getSiguiente() != null) {
            // Si el siguiente nodo es el que buscamos
            if (actual.getSiguiente().getPedido().getId() == id) {
                // Saltar el nodo (eliminarlo de la cadena)
                actual.setSiguiente(actual.getSiguiente().getSiguiente());
                return true;
            }
            // Pasar al siguiente nodo
            actual = actual.getSiguiente();
        }

        // Si no se encontro, devolver false
        return false;
    }

    // Contar cuantos pedidos hay en la lista
    public int contarPedidos() {
        int contador = 0;
        Node actual = cabeza;

        // Recorrer toda la lista contando
        while (actual != null) {
            contador++;
            actual = actual.getSiguiente();
        }

        return contador;
    }

    // Obtener la cabeza de la lista (para recorrerla desde afuera)
    public Node getCabeza() {
        return cabeza;
    }

    // Metodo publico para calcular el total de forma recursiva
    public double calcularTotalRecursivo() {
        return calcularTotalRecursivo(cabeza);
    }

    // Metodo privado recursivo que hace el calculo real
    // Recibe un nodo y suma su monto mas el total de los siguientes
    private double calcularTotalRecursivo(Node nodo) {
        // Caso base: si el nodo es null, no hay mas que sumar
        if (nodo == null) {
            return 0.0;
        }

        // Caso recursivo: sumar el monto de este nodo mas el total de los siguientes
        return nodo.getPedido().getMonto() + calcularTotalRecursivo(nodo.getSiguiente());
    }
}