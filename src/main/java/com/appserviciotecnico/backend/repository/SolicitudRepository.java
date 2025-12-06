package com.appserviciotecnico.backend.repository;

import com.appserviciotecnico.backend.entity.Solicitud;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SolicitudRepository extends JpaRepository<Solicitud, Long> {

    // Buscar solicitudes por estado
    List<Solicitud> findByEstado(String estado);

    // Buscar por título (búsqueda parcial, ignorando mayúsculas)
    List<Solicitud> findByTituloContainingIgnoreCase(String titulo);

    // Ordenar por fecha de creación descendente
    List<Solicitud> findAllByOrderByFechaCreacionDesc();
}

