package com.fco.orderfood.api.controllers;

import com.fco.orderfood.api.model.CozinhasXmlWrapper;
import com.fco.orderfood.domain.exceptions.EntidadeNaoEncontradaException;
import com.fco.orderfood.domain.model.Cozinha;
import com.fco.orderfood.domain.repository.CozinhaRepository;
import com.fco.orderfood.domain.service.CozinhaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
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
    private CozinhaService cozinhaService;

    @GetMapping()
    public ResponseEntity<List<Cozinha>> listar() {
        List<Cozinha> cozinhas = cozinhaService.listar();
        return ResponseEntity.status(HttpStatus.OK).body(cozinhas);
    }

    @GetMapping(produces = {MediaType.APPLICATION_XML_VALUE})
    public ResponseEntity<CozinhasXmlWrapper> listarXml() {
        CozinhasXmlWrapper cozinhasXmlWrappers = new CozinhasXmlWrapper(cozinhaService.listar());
        return new ResponseEntity<>(cozinhasXmlWrappers, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cozinha> listarPorId(@PathVariable Long id) {
        Cozinha cozinha = cozinhaService.buscarPorId(id);
        if (cozinha != null) {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(cozinha);
        }

        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Cozinha> cadastrar(@RequestBody Cozinha cozinha) {
        cozinha = cozinhaService.cadastrar(cozinha);
        return new ResponseEntity<>(cozinha, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cozinha> editar(@RequestBody Cozinha cozinha, @PathVariable Long id) {
        try {
            cozinha = cozinhaService.atualizar(cozinha, id);
            return new ResponseEntity<>(cozinha, HttpStatus.OK);
        } catch (EntidadeNaoEncontradaException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        try {
            cozinhaService.remover(id);
            return ResponseEntity.noContent().build();
        } catch (EntidadeNaoEncontradaException e ) {
            return ResponseEntity.notFound().build();
        } catch (DataIntegrityViolationException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
    }
}
