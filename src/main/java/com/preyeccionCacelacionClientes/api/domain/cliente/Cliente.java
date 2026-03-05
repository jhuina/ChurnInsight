package com.preyeccionCacelacionClientes.api.domain.cliente;

import com.preyeccionCacelacionClientes.api.domain.prediction.PredictionChurn;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@Table(name = "clientes")
@Entity
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany(mappedBy =  "cliente", cascade = CascadeType.ALL)
    private List<PredictionChurn> predicciones;

    @Column(name = "attrition_flag")
    private Integer attritionFlag;

    @Column(name = "customer_age")
    private Integer customerAge;

    @Column(name = "months_inactive_12_mon")
    private Integer monthsInactive12Mon;

    @Column(name = "contacts_count_12_mon")
    private Integer contactsCount12Mon;

    @Column(name = "total_ct_chng_q4_q1", precision = 10, scale = 4)
    private BigDecimal totalCtChngQ4Q1;

    @Column(name = "avg_utilization_ratio", precision = 10, scale = 4)
    private BigDecimal avgUtilizationRatio;

    @Column(name = "low_relationship_count")
    private Integer lowRelationshipCount;

    @Column(name = "gender_m")
    private Integer genderM;

    @Column(name = "card_category_gold")
    private Integer cardCategoryGold;

    @Column(name = "card_category_platinum")
    private Integer cardCategoryPlatinum;

    @Column(name = "card_category_silver")
    private Integer cardCategorySilver;

}
