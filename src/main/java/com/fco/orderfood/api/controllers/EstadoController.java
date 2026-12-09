package com.fco.orderfood.api.controllers;

import com.fco.orderfood.domain.model.Cozinha;
import com.fco.orderfood.domain.model.Estado;
import com.fco.orderfood.repositories.EstadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/estados")
public class EstadoController {

    @Autowired
    private EstadoRepository estadoRepository;

    @GetMapping
    public ResponseEntity<List<Estado>> listar() {
        List<Estado> estados = estadoRepository.listar();
        return new ResponseEntity<>(estados, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Estado> listarPorId(@PathVariable Long id) {
        Estado estado = estadoRepository.buscarPorId(id);
        return new ResponseEntity<>(estado, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Estado> cadastrar(@RequestBody Estado estado) {
        estado = estadoRepository.cadastrar(estado);
        return new ResponseEntity<>(estado, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Estado> editar(@RequestBody Estado estado, @PathVariable Long id) {
        estado = estadoRepository.alterar(estado, id);
        return new ResponseEntity<>(estado, HttpStatus.OK);
    }
}
