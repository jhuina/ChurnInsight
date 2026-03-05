package com.preyeccionCacelacionClientes.api.service;

import com.preyeccionCacelacionClientes.api.domain.cliente.Cliente;
import com.preyeccionCacelacionClientes.api.domain.cliente.ClienteRepository;
import com.preyeccionCacelacionClientes.api.domain.prediction.*;
import com.preyeccionCacelacionClientes.api.exception.ExternalServiceException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PredictionService {

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private PredictionRepository predictionRepository;

    @Autowired
    private RestTemplate restTemplate;

    private final String API_URL = "http://localhost:5000/predict";

    public PredictionResponse procesarPrediccion(PredictionRequest request) {
        Cliente cliente = clienteRepository.findById(request.clienteId())
                .orElseThrow(()-> new RuntimeException("Cliente no encontrado con ID: " + request.clienteId()));
        PredictionResponse response;
        try {
            ResponseEntity<PredictionResponse> respuesta = restTemplate.postForEntity(
                    API_URL,
                    cliente,
                    PredictionResponse.class
            );
            response = respuesta.getBody();
        } catch (Exception e) {
            throw new ExternalServiceException("No se pudo conectar al microservicio en " + API_URL);
        }

        if(response != null){
            PredictionChurn nuevaPrediccion  = new PredictionChurn();
            nuevaPrediccion.setCliente(cliente);
            nuevaPrediccion.setProbabilidad(response.probabilidad());

            nuevaPrediccion.setPrediccion(response.probabilidad().doubleValue() >= 0.5 ? 1 : 0);

            nuevaPrediccion.setFechaPrediccion(LocalDateTime.now());

            predictionRepository.save(nuevaPrediccion);
        }
        return response;
    }

    public List<PredictionHistorylResponse> obtenerHistorialPorCliente(Long clienteId){
        return predictionRepository.findByClienteId(clienteId)
                .stream()
                .map(p -> new PredictionHistorylResponse(
                        p.getId(),
                        p.getProbabilidad(),
                        p.getPrediccion(),
                        p.getFechaPrediccion()
                ))
                .collect(Collectors.toList());
    }

    public List<PredictionHistorylResponse> listarTodas(){
        return predictionRepository.findAll()
                .stream()
                .map(p -> new PredictionHistorylResponse(
                        p.getId(),
                        p.getProbabilidad(),
                        p.getPrediccion(),
                        p.getFechaPrediccion()
                ))
                .collect(Collectors.toList());
    }

    public StatsReponse obtenerEstadisticas(){
        long total = predictionRepository.count();
        long altoRiesgo = predictionRepository.countByPrediccion(1);

        double tasa = total > 0 ? (altoRiesgo * 100.00) / total : 0;
        return new StatsReponse(
                total,
                altoRiesgo,
                tasa
        );
    }
}
