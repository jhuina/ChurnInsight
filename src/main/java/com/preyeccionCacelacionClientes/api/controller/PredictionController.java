package com.preyeccionCacelacionClientes.api.controller;

import com.preyeccionCacelacionClientes.api.domain.prediction.PredictionHistorylResponse;
import com.preyeccionCacelacionClientes.api.domain.prediction.PredictionRequest;
import com.preyeccionCacelacionClientes.api.domain.prediction.PredictionResponse;
import com.preyeccionCacelacionClientes.api.domain.prediction.StatsReponse;
import com.preyeccionCacelacionClientes.api.service.PredictionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/predict")
public class PredictionController {

    @Autowired
    private PredictionService predictionService;

    @PostMapping
    public ResponseEntity<PredictionResponse> realizarPrediccion(@RequestBody @Valid PredictionRequest request){
        PredictionResponse response = predictionService.procesarPrediccion(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<List<PredictionHistorylResponse>> historialCliente(
            @PathVariable Long clienteId){
        return ResponseEntity.ok(predictionService.obtenerHistorialPorCliente(clienteId));
    }

    @GetMapping
    public ResponseEntity<List<PredictionHistorylResponse>> listarTodas(){
        return ResponseEntity.ok(predictionService.listarTodas());
    }

    @GetMapping("/stats")
    public ResponseEntity<StatsReponse> obtenerStats(){
        return ResponseEntity.ok(predictionService.obtenerEstadisticas());
    }


}
