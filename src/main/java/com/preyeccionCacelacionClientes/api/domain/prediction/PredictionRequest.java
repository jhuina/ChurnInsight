package com.preyeccionCacelacionClientes.api.domain.prediction;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record PredictionRequest(
       @NotNull Long clienteId

) {
}
