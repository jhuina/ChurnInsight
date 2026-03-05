package com.preyeccionCacelacionClientes.api.domain.prediction;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PredictionHistorylResponse(
        Long id,
        BigDecimal probabilidad,
        Integer prediccion,
        LocalDateTime fechaPrediccion
) {
}
