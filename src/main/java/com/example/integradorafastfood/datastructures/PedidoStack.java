package com.example.integradorafastfood.datastructures;

import com.example.integradorafastfood.model.HistorialOperacion;

public class PedidoStack {

    // guarda
    private HistorialOperacion[] arreglo;
    private int tope;//ultimo agregado

    public PedidoStack() {
        this.arreglo = new HistorialOperacion[10];
        this.tope = 0;
    }

    public PedidoStack(int tamanioInicial) {
        this.arreglo = new HistorialOperacion[tamanioInicial];
        this.tope = 0;
    }

    // Agregar una operacion en el tope de la pila
    public void apilar(HistorialOperacion operacion) {
        verificarCapacidad();

        arreglo[tope] = operacion;

        //sima el tope
        tope++;
    }

    // Saca tpe operacion del tope de la pila
    public HistorialOperacion desapilar() {
        if (estaVacia()) {
            return null;
        }
        tope--;

        HistorialOperacion operacionSacada = arreglo[tope];
        arreglo[tope] = null;

        return operacionSacada;
    }

    // Ver tope sin sacarla
    public HistorialOperacion verTope() {
        if (estaVacia()) {
            return null;
        }
        return arreglo[tope - 1];
    }
    public boolean estaVacia() {
        return tope == 0;
    }

   //ctdad de elementos en la pila
    public int obtenerTamanio() {
        return tope;
    }

    public void limpiar() {//limpia la pila
        // recorrer desde el tope hasta abajo
        for (int i = tope - 1; i >= 0; i--) {
            arreglo[i] = null;
        }
        // otra vez el tope a 0
        tope = 0;
    }
    private void verificarCapacidad() {
        // si tope llego al limite del arreglo
        if (tope == arreglo.length) {
            int nuevoTamanio = arreglo.length * 2;//doblar el tamanio

            HistorialOperacion[] nuevoArreglo = new HistorialOperacion[nuevoTamanio];//crea mas grandeee

            // Copia viejo al nuevo
            for (int i = 0; i < arreglo.length; i++) {
                nuevoArreglo[i] = arreglo[i];
            }

            // Reemplazar el arreglo viejo
            arreglo = nuevoArreglo;
        }
    }
}