package com.preyeccionCacelacionClientes.api.domain.prediction;

import com.preyeccionCacelacionClientes.api.domain.cliente.Cliente;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name="predicciones_churn")

public class PredictionChurn {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;
    private BigDecimal probabilidad;
    private Integer prediccion;
    @Column(name = "fecha_prediccion")
    private LocalDateTime fechaPrediccion;
}
