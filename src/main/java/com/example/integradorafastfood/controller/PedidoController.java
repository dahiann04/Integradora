package com.example.integradorafastfood.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.integradorafastfood.dto.PedidoRequest;
import com.example.integradorafastfood.dto.PedidoResponse;
import com.example.integradorafastfood.service.PedidoService;
import com.example.integradorafastfood.service.PedidoService.EstadisticasResponse;
import com.example.integradorafastfood.service.PedidoService.RollbackResponse;
import com.example.integradorafastfood.service.PedidoService.TotalRecursivoResponse;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    @Autowired
    private PedidoService servicio;

    @PostMapping
    public ResponseEntity<?> registrarPedido(@RequestBody PedidoRequest request) {
        try {
            PedidoResponse respuesta = servicio.crearPedido(request);

            return ResponseEntity.ok(respuesta);

        } catch (IllegalArgumentException excepcion) {

            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(excepcion.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<?> listarTodos() {
        PedidoResponse[] pedidos = servicio.obtenerTodosPedidos();

        return ResponseEntity.ok(pedidos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable int id) {
        PedidoResponse pedido = servicio.buscarPedidoPorId(id);

        if (pedido == null) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Pedido no encontrado");
        }

        return ResponseEntity.ok(pedido);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> cancelarPedido(@PathVariable int id) {
        PedidoResponse pedido = servicio.cancelarPedido(id);

        if (pedido == null) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Pedido no encontrado");
        }
        RespuestaCancelar respuesta = new RespuestaCancelar();
        respuesta.setMensaje("Pedido cancelado correctamente");
        respuesta.setPedido(pedido);

        return ResponseEntity.ok(respuesta);
    }

    @PostMapping("/despachar")
    public ResponseEntity<?> despacharPedido() {
        try {
            PedidoResponse pedido = servicio.despacharSiguientePedido();
            RespuestaDespachar respuesta = new RespuestaDespachar();
            respuesta.setMensaje("Pedido despachado correctamente");
            respuesta.setPedido(pedido);
            return ResponseEntity.ok(respuesta);

        } catch (IllegalStateException excepcion) {
            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body(excepcion.getMessage());
        }
    }
    @GetMapping("/estadisticas")
    public ResponseEntity<?> obtenerEstadisticas() {
        EstadisticasResponse estadisticas = servicio.obtenerEstadisticas();
        return ResponseEntity.ok(estadisticas);
    }
    @GetMapping("/total-recursivo")
    public ResponseEntity<?> calcularTotalRecursivo() {
        TotalRecursivoResponse respuesta = servicio.calcularTotalRecursivo();
        return ResponseEntity.ok(respuesta);
    }
    @PostMapping("/rollback")
    public ResponseEntity<?> hacerRollback() {
        RollbackResponse respuesta = servicio.hacerRollback();
        if (respuesta == null) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("No hay operaciones para deshacer");
        }
        return ResponseEntity.ok(respuesta);
    }

    private static class RespuestaCancelar {
        private String mensaje;
        private PedidoResponse pedido;

        public RespuestaCancelar() {
        }
        public String getMensaje() {
            return mensaje;
        }
        public void setMensaje(String mensaje) {
            this.mensaje = mensaje;
        }
        public PedidoResponse getPedido() {
            return pedido;
        }
        public void setPedido(PedidoResponse pedido) {
            this.pedido = pedido;
        }
    }

    private static class RespuestaDespachar {
        private String mensaje;
        private PedidoResponse pedido;

        public RespuestaDespachar() {
        }
        public String getMensaje() {
            return mensaje;
        }
        public void setMensaje(String mensaje) {
            this.mensaje = mensaje;
        }
        public PedidoResponse getPedido() {
            return pedido;
        }
        public void setPedido(PedidoResponse pedido) {
            this.pedido = pedido;
        }
    }
}