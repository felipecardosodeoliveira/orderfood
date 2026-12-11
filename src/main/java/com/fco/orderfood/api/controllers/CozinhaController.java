package com.fco.orderfood.api.controllers;

import com.fco.orderfood.api.model.CozinhasXmlWrapper;
import com.fco.orderfood.domain.model.Cozinha;
import com.fco.orderfood.repositories.CozinhaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// GET /cozinhas HTTP/1.1
@RestController
@RequestMapping("/cozinhas")
public class CozinhaController {

    @Autowired
    private CozinhaRepository cozinhaRepository;

    @GetMapping()
    public ResponseEntity<List<Cozinha>> listar() {
        List<Cozinha> cozinhas = cozinhaRepository.listar();
        return new ResponseEntity<>(cozinhas, HttpStatus.OK);
    }

    @GetMapping(produces = {MediaType.APPLICATION_XML_VALUE})
    public ResponseEntity<CozinhasXmlWrapper> listarXml() {
        CozinhasXmlWrapper cozinhasXmlWrappers = new CozinhasXmlWrapper(cozinhaRepository.listar());
        return new ResponseEntity<>(cozinhasXmlWrappers, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cozinha> listarPorId(@PathVariable Long id) {
        Cozinha cozinha = cozinhaRepository.buscarPorId(id);
        return new ResponseEntity<>(cozinha, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Cozinha> cadastrar(@RequestBody Cozinha cozinha) {
        cozinha = cozinhaRepository.cadastrar(cozinha);
        return new ResponseEntity<>(cozinha, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cozinha> editar(@RequestBody Cozinha cozinha, @PathVariable Long id) {
        cozinha = cozinhaRepository.alterar(cozinha, id);
        return new ResponseEntity<>(cozinha, HttpStatus.OK);
    }

}
