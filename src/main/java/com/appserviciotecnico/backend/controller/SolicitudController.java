package com.appserviciotecnico.backend.controller;

import com.appserviciotecnico.backend.entity.Solicitud;
import com.appserviciotecnico.backend.service.SolicitudService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/solicitudes")
@CrossOrigin(origins = "*") // Permitir peticiones desde cualquier origen (Android)
public class SolicitudController {

    @Autowired
    private SolicitudService solicitudService;

    // GET /api/solicitudes - Obtener todas las solicitudes
    @GetMapping
    public ResponseEntity<List<Solicitud>> obtenerTodas() {
        List<Solicitud> solicitudes = solicitudService.obtenerTodas();
        return ResponseEntity.ok(solicitudes);
    }

    // GET /api/solicitudes/{id} - Obtener una solicitud por ID
    @GetMapping("/{id}")
    public ResponseEntity<Solicitud> obtenerPorId(@PathVariable Long id) {
        Optional<Solicitud> solicitud = solicitudService.obtenerPorId(id);
        return solicitud.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/solicitudes - Crear nueva solicitud
    @PostMapping
    public ResponseEntity<Solicitud> crear(@Valid @RequestBody Solicitud solicitud) {
        Solicitud nuevaSolicitud = solicitudService.crear(solicitud);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevaSolicitud);
    }

    // PUT /api/solicitudes/{id} - Actualizar solicitud existente
    @PutMapping("/{id}")
    public ResponseEntity<Solicitud> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Solicitud solicitud) {
        try {
            Solicitud solicitudActualizada = solicitudService.actualizar(id, solicitud);
            return ResponseEntity.ok(solicitudActualizada);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE /api/solicitudes/{id} - Eliminar solicitud
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        try {
            solicitudService.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // GET /api/solicitudes/estado/{estado} - Buscar por estado
    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<Solicitud>> buscarPorEstado(@PathVariable String estado) {
        List<Solicitud> solicitudes = solicitudService.buscarPorEstado(estado);
        return ResponseEntity.ok(solicitudes);
    }

    // GET /api/solicitudes/buscar?titulo=xxx - Buscar por título
    @GetMapping("/buscar")
    public ResponseEntity<List<Solicitud>> buscarPorTitulo(@RequestParam String titulo) {
        List<Solicitud> solicitudes = solicitudService.buscarPorTitulo(titulo);
        return ResponseEntity.ok(solicitudes);
    }
}

