package com.appserviciotecnico.backend.service;

import com.appserviciotecnico.backend.entity.Solicitud;
import com.appserviciotecnico.backend.repository.SolicitudRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SolicitudService {

    @Autowired
    private SolicitudRepository solicitudRepository;

    // Obtener todas las solicitudes
    public List<Solicitud> obtenerTodas() {
        return solicitudRepository.findAllByOrderByFechaCreacionDesc();
    }

    // Obtener una solicitud por ID
    public Optional<Solicitud> obtenerPorId(Long id) {
        return solicitudRepository.findById(id);
    }

    // Crear una nueva solicitud
    public Solicitud crear(Solicitud solicitud) {
        // Si no tiene estado, asignar PENDIENTE por defecto
        if (solicitud.getEstado() == null || solicitud.getEstado().isEmpty()) {
            solicitud.setEstado("PENDIENTE");
        }
        return solicitudRepository.save(solicitud);
    }

    // Actualizar una solicitud existente
    public Solicitud actualizar(Long id, Solicitud solicitudActualizada) {
        Optional<Solicitud> solicitudExistente = solicitudRepository.findById(id);
        
        if (solicitudExistente.isPresent()) {
            Solicitud solicitud = solicitudExistente.get();
            solicitud.setTitulo(solicitudActualizada.getTitulo());
            solicitud.setDescripcion(solicitudActualizada.getDescripcion());
            solicitud.setEstado(solicitudActualizada.getEstado());
            return solicitudRepository.save(solicitud);
        }
        
        throw new RuntimeException("Solicitud no encontrada con ID: " + id);
    }

    // Eliminar una solicitud
    public void eliminar(Long id) {
        if (!solicitudRepository.existsById(id)) {
            throw new RuntimeException("Solicitud no encontrada con ID: " + id);
        }
        solicitudRepository.deleteById(id);
    }

    // Buscar por estado
    public List<Solicitud> buscarPorEstado(String estado) {
        return solicitudRepository.findByEstado(estado);
    }

    // Buscar por título
    public List<Solicitud> buscarPorTitulo(String titulo) {
        return solicitudRepository.findByTituloContainingIgnoreCase(titulo);
    }
}

