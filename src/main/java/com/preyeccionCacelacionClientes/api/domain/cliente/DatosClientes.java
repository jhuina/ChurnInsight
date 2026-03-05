package com.preyeccionCacelacionClientes.api.domain.cliente;

import java.math.BigDecimal;

public record DatosClientes(
        Long id,
        Integer attritionFlag,
        Integer customerAge,
        Integer monthsInactive12Mon,
        Integer contactsCount12Mon,
        BigDecimal totalCtChngQ4Q1,
        BigDecimal avgUtilizationRatio,
        Integer lowRelationshipCount,
        Integer genderM,
        Integer cardCategoryGold,
        Integer cardCategoryPlatinum,
        Integer cardCategorySilver
) {
}
