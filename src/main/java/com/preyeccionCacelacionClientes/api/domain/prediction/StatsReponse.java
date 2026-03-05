package com.preyeccionCacelacionClientes.api.domain.prediction;

public record StatsReponse(
        long totalevaluados,
        long clienteAltoRiesgo,
        double tasaChurn
) {
}
