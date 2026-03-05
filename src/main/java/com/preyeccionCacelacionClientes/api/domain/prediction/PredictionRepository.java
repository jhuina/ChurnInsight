package com.preyeccionCacelacionClientes.api.domain.prediction;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PredictionRepository extends JpaRepository<PredictionChurn, Long> {
    List<PredictionChurn> findByClienteId(Long clienteId);
    long countByPrediccion(Integer prediccion);
}
