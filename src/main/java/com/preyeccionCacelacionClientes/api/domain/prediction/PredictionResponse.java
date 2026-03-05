package com.preyeccionCacelacionClientes.api.domain.prediction;

import java.math.BigDecimal;

public record PredictionResponse(
        String prevision,
        BigDecimal probabilidad
) {
}
