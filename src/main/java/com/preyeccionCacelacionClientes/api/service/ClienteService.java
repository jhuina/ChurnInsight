package com.preyeccionCacelacionClientes.api.service;

import com.preyeccionCacelacionClientes.api.domain.cliente.ClienteRepository;
import com.preyeccionCacelacionClientes.api.domain.cliente.DatosClientes;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClienteService {
    @Autowired
    private ClienteRepository clienteRepository;

    public List<DatosClientes> listarClientes(){
        return clienteRepository.findAll().stream()
                .map(cliente ->  new DatosClientes(
                        cliente.getId(),
                        cliente.getAttritionFlag(),
                        cliente.getCustomerAge(),
                        cliente.getMonthsInactive12Mon(),
                        cliente.getContactsCount12Mon(),
                        cliente.getTotalCtChngQ4Q1(),
                        cliente.getAvgUtilizationRatio(),
                        cliente.getLowRelationshipCount(),
                        cliente.getGenderM(),
                        cliente.getCardCategoryGold(),
                        cliente.getCardCategoryPlatinum(),
                        cliente.getCardCategorySilver()
                )).collect(Collectors.toList());
    }
}
