package com.example.integradorafastfood.service;

import org.springframework.stereotype.Service;
import com.example.integradorafastfood.datastructures.Node;
import com.example.integradorafastfood.datastructures.PedidoQueue;
import com.example.integradorafastfood.datastructures.PedidoStack;
import com.example.integradorafastfood.datastructures.SinglyLinkedList;
import com.example.integradorafastfood.dto.PedidoRequest;
import com.example.integradorafastfood.dto.PedidoResponse;
import com.example.integradorafastfood.model.HistorialOperacion;
import com.example.integradorafastfood.model.Pedido;

@Service
public class PedidoService {
    // Estructuras de datos propias
    private SinglyLinkedList listaTodosPedidos;  // Guarda TODOS los pedidos
    private PedidoQueue colaPendientes;          // Guarda solo los pendientes de despachar
    private PedidoStack pilaHistorial;           // Guarda el historial de operaciones

    // Contador para generar ids unicos
    private int contadorId;
    // Constructor: inicializa las estructuras vacias
    public PedidoService() {
        this.listaTodosPedidos = new SinglyLinkedList();
        this.colaPendientes = new PedidoQueue();
        this.pilaHistorial = new PedidoStack();
        this.contadorId = 0;
    }
    // Metodo 1: Registrar un nuevo pedido
    public PedidoResponse crearPedido(PedidoRequest request) {
        // Validar que el nombre del cliente no este vacio
        if (request.getNombreCliente() == null || request.getNombreCliente().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del cliente no puede estar vacio");
        }
        // Validar que la descripcion no este vacia
        if (request.getDescripcion() == null || request.getDescripcion().trim().isEmpty()) {
            throw new IllegalArgumentException("La descripcion no puede estar vacia");
        }
        // Validar que el monto sea mayor a 0
        if (request.getMonto() <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor a 0");
        }
        // Incrementar el contador para generar un nuevo id
        contadorId++;
        // Crear el nuevo pedido con estado REGISTRADO
        Pedido nuevoPedido = new Pedido(
                contadorId,
                request.getNombreCliente(),
                request.getDescripcion(),
                request.getMonto(),
                "REGISTRADO"
        );
        // Agregar el pedido a la lista principal
        listaTodosPedidos.agregar(nuevoPedido);
        // Agregar el pedido a la cola de pendientes
        colaPendientes.encolar(nuevoPedido);
        // Guardar la operacion en el historial
        // Como es crear, el pedido anterior es null
        HistorialOperacion operacion = new HistorialOperacion(
                "CREAR",
                null,
                nuevoPedido
        );
        pilaHistorial.apilar(operacion);
        // Devolver la respuesta
        return new PedidoResponse(nuevoPedido);
    }
    // Metodo 2: Listar todos los pedidos
    public PedidoResponse[] obtenerTodosPedidos() {
        // Contar cuantos pedidos hay
        int totalPedidos = listaTodosPedidos.contarPedidos();
        // Crear un arreglo para guardar las respuestas
        PedidoResponse[] respuestas = new PedidoResponse[totalPedidos];
        // Empezar desde la cabeza de la lista
        Node actual = listaTodosPedidos.getCabeza();
        int indice = 0;
        // Recorrer toda la lista
        while (actual != null) {
            // Obtener el pedido del nodo actual
            Pedido pedido = actual.getPedido();
            // Crear una respuesta y agregarla al arreglo
            respuestas[indice] = new PedidoResponse(pedido);
            // Avanzar al siguiente nodo
            indice++;
            actual = actual.getSiguiente();
        }
        return respuestas;
    }
    // Metodo 3: Buscar un pedido por su id
    public PedidoResponse buscarPedidoPorId(int id) {
        // Buscar el pedido en la lista
        Pedido pedido = listaTodosPedidos.buscarPorId(id);
        // Si no existe, devolver null
        if (pedido == null) {
            return null;
        }
        // Si existe, devolver la respuesta
        return new PedidoResponse(pedido);
    }
    // Metodo 4: Cancelar un pedido
    public PedidoResponse cancelarPedido(int id) {
        // Buscar el pedido en la lista
        Pedido pedido = listaTodosPedidos.buscarPorId(id);
        // Si no existe, devolver null
        if (pedido == null) {
            return null;
        }
        // Guardar el estado anterior del pedido para el historial
        String estadoAnterior = pedido.getEstado();

        // Crear una copia del pedido antes de modificarlo
        Pedido pedidoAntes = new Pedido(
                pedido.getId(),
                pedido.getNombreCliente(),
                pedido.getDescripcion(),
                pedido.getMonto(),
                estadoAnterior  // Guardar el estado real anterior
        );
        // Cambiar el estado del pedido a CANCELADO
        pedido.setEstado("CANCELADO");
        // Eliminar el pedido de la cola de pendientes (si estaba ahi)
        colaPendientes.eliminarPorId(id);
        // Guardar la operacion en el historial
        HistorialOperacion operacion = new HistorialOperacion(
                "CANCELAR",
                pedidoAntes,
                pedido
        );
        pilaHistorial.apilar(operacion);
        // Devolver la respuesta
        return new PedidoResponse(pedido);
    }
    // Metodo 5: Despachar el siguiente pedido de la cola
    public PedidoResponse despacharSiguientePedido() {
        // Verificar si hay pedidos en la cola
        if (colaPendientes.estaVacia()) {
            throw new IllegalStateException("No hay pedidos en cola para despachar");
        }

        // Sacar el primer pedido de la cola
        Pedido pedidoDeCola = colaPendientes.desencolar();

        // Buscar el mismo pedido en la lista principal para actualizarlo
        Pedido pedidoEnLista = listaTodosPedidos.buscarPorId(pedidoDeCola.getId());

        // Guardar el estado anterior para el historial
        Pedido pedidoAntes = new Pedido(
                pedidoEnLista.getId(),
                pedidoEnLista.getNombreCliente(),
                pedidoEnLista.getDescripcion(),
                pedidoEnLista.getMonto(),
                pedidoEnLista.getEstado()
        );

        // Cambiar el estado a DESPACHADO
        pedidoEnLista.setEstado("DESPACHADO");

        // Crear la copia del pedido despues del cambio
        Pedido pedidoDespues = new Pedido(
                pedidoEnLista.getId(),
                pedidoEnLista.getNombreCliente(),
                pedidoEnLista.getDescripcion(),
                pedidoEnLista.getMonto(),
                "DESPACHADO"
        );

        // Guardar la operacion en el historial
        HistorialOperacion operacion = new HistorialOperacion(
                "DESPACHAR",
                pedidoAntes,
                pedidoDespues
        );
        pilaHistorial.apilar(operacion);

        // Devolver la respuesta
        return new PedidoResponse(pedidoEnLista);
    }

    // Metodo 6: Obtener estadisticas de los pedidos
    public EstadisticasResponse obtenerEstadisticas() {
        int totalPedidos = 0;
        int totalRegistrados = 0;
        int totalDespachados = 0;
        int totalCancelados = 0;

        // Recorrer toda la lista contando por estado
        Node actual = listaTodosPedidos.getCabeza();

        while (actual != null) {
            Pedido pedido = actual.getPedido();
            totalPedidos++;

            // Contar segun el estado
            String estado = pedido.getEstado();
            if (estado.equals("REGISTRADO")) {
                totalRegistrados++;
            } else if (estado.equals("DESPACHADO")) {
                totalDespachados++;
            } else if (estado.equals("CANCELADO")) {
                totalCancelados++;
            }

            // Avanzar al siguiente nodo
            actual = actual.getSiguiente();
        }

        // Calcular el monto total usando el metodo recursivo
        double totalMonto = listaTodosPedidos.calcularTotalRecursivo();

        // Crear y devolver la respuesta
        EstadisticasResponse respuesta = new EstadisticasResponse();
        respuesta.setTotalPedidos(totalPedidos);
        respuesta.setTotalMonto(totalMonto);
        respuesta.setTotalRegistrados(totalRegistrados);
        respuesta.setTotalDespachados(totalDespachados);
        respuesta.setTotalCancelados(totalCancelados);

        return respuesta;
    }

    // Metodo 7: Calcular el total recursivo
    public TotalRecursivoResponse calcularTotalRecursivo() {
        // Usar el metodo recursivo de la lista
        double total = listaTodosPedidos.calcularTotalRecursivo();

        // Crear y devolver la respuesta
        TotalRecursivoResponse respuesta = new TotalRecursivoResponse();
        respuesta.setTotalMontoRecursivo(total);

        return respuesta;
    }

    // Metodo 8: Hacer rollback (deshacer ultima operacion)
    public RollbackResponse hacerRollback() {
        // Verificar si hay operaciones en el historial
        if (pilaHistorial.estaVacia()) {
            return null;
        }
        // Sacar la ultima operacion del historial
        HistorialOperacion operacion = pilaHistorial.desapilar();
        // Obtener los pedidos del historial
        Pedido pedidoAntes = operacion.getPedidoAntes();
        Pedido pedidoDespues = operacion.getPedidoDespues();
        // Actuar segun el tipo de operacion
        String tipoOperacion = operacion.getTipoOperacion();

        if (tipoOperacion.equals("CREAR")) {
            // Si se creo un pedido, hay que eliminarlo
            if (pedidoDespues != null) {
                // Eliminar de la lista principal
                listaTodosPedidos.eliminarPorId(pedidoDespues.getId());
                // Eliminar de la cola de pendientes
                colaPendientes.eliminarPorId(pedidoDespues.getId());
            }

        } else if (tipoOperacion.equals("CANCELAR")) {
            // Si se cancelo un pedido, restaurar su estado anterior
            if (pedidoAntes != null) {
                // Buscar el pedido en la lista
                Pedido pedidoEnLista = listaTodosPedidos.buscarPorId(pedidoAntes.getId());
                if (pedidoEnLista != null) {
                    // Restaurar el estado anterior
                    pedidoEnLista.setEstado(pedidoAntes.getEstado());

                    // Si el estado anterior era REGISTRADO, volver a encolar
                    if (pedidoAntes.getEstado().equals("REGISTRADO")) {
                        colaPendientes.encolar(pedidoEnLista);
                    }
                }
            }

        } else if (tipoOperacion.equals("DESPACHAR")) {
            // Si se despacho un pedido, restaurar su estado y volver a encolar
            if (pedidoAntes != null) {
                // Buscar el pedido en la lista
                Pedido pedidoEnLista = listaTodosPedidos.buscarPorId(pedidoAntes.getId());
                if (pedidoEnLista != null) {
                    // Restaurar el estado anterior
                    pedidoEnLista.setEstado(pedidoAntes.getEstado());
                    // Volver a agregar a la cola
                    colaPendientes.encolar(pedidoEnLista);
                }
            }
        }

        // Determinar cual pedido devolver en la respuesta
        Pedido pedidoAfectado;
        if (pedidoAntes != null) {
            pedidoAfectado = pedidoAntes;
        } else {
            pedidoAfectado = pedidoDespues;
        }
        // Crear y devolver la respuesta
        RollbackResponse respuesta = new RollbackResponse();
        respuesta.setMensaje("Rollback realizado correctamente");
        respuesta.setOperacionRevertida(tipoOperacion);
        respuesta.setPedido(new PedidoResponse(pedidoAfectado));

        return respuesta;
    }

    // Clase interna para la respuesta de estadisticas
    public static class EstadisticasResponse {
        private int totalPedidos;
        private double totalMonto;
        private int totalRegistrados;
        private int totalDespachados;
        private int totalCancelados;
        public EstadisticasResponse() {
        }
        public int getTotalPedidos() {
            return totalPedidos;
        }
        public void setTotalPedidos(int totalPedidos) {
            this.totalPedidos = totalPedidos;
        }
        public double getTotalMonto() {
            return totalMonto;
        }
        public void setTotalMonto(double totalMonto) {
            this.totalMonto = totalMonto;
        }
        public int getTotalRegistrados() {
            return totalRegistrados;
        }
        public void setTotalRegistrados(int totalRegistrados) {
            this.totalRegistrados = totalRegistrados;
        }
        public int getTotalDespachados() {
            return totalDespachados;
        }
        public void setTotalDespachados(int totalDespachados) {
            this.totalDespachados = totalDespachados;
        }
        public int getTotalCancelados() {
            return totalCancelados;
        }
        public void setTotalCancelados(int totalCancelados) {
            this.totalCancelados = totalCancelados;
        }
    }
    // Clase interna para la respuesta del total recursivo
    public static class TotalRecursivoResponse {
        private double totalMontoRecursivo;

        public TotalRecursivoResponse() {
        }

        public double getTotalMontoRecursivo() {
            return totalMontoRecursivo;
        }
        public void setTotalMontoRecursivo(double totalMontoRecursivo) {
            this.totalMontoRecursivo = totalMontoRecursivo;
        }
    }
    // Clase interna para la respuesta del rollback
    public static class RollbackResponse {
        private String mensaje;
        private String operacionRevertida;
        private PedidoResponse pedido;

        public RollbackResponse() {
        }
        public String getMensaje() {
            return mensaje;
        }
        public void setMensaje(String mensaje) {
            this.mensaje = mensaje;
        }
        public String getOperacionRevertida() {
            return operacionRevertida;
        }
        public void setOperacionRevertida(String operacionRevertida) {
            this.operacionRevertida = operacionRevertida;
        }
        public PedidoResponse getPedido() {
            return pedido;
        }
        public void setPedido(PedidoResponse pedido) {
            this.pedido = pedido;
        }
    }
}