package com.preyeccionCacelacionClientes.api.controller;

import com.preyeccionCacelacionClientes.api.domain.cliente.ClienteRepository;
import com.preyeccionCacelacionClientes.api.domain.cliente.DatosClientes;
import com.preyeccionCacelacionClientes.api.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {
    @Autowired
    private ClienteService clienteService;

    @GetMapping
    public ResponseEntity<List<DatosClientes>> listarTodos() {
        List<DatosClientes> clientes = clienteService.listarClientes();
        return ResponseEntity.ok(clientes);
    }



}
