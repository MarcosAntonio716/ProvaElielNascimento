package com.ma.prova.controller;

import com.ma.prova.model.Produto;
import com.ma.prova.service.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService service;

    @PostMapping("/api/produtos")
    public Produto save(@RequestBody Produto produto) {
        return service.save(produto);
    }

    @GetMapping("/api/produtos")
    public List<Produto> findAll() {
        return service.findAll();
    }

    @GetMapping("/api/produtos/{id}")
    public Optional<Produto> findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PutMapping("/api/produtos/{id}")
    public Produto update(@RequestBody Produto produto, @PathVariable Long id) {
        return service.update(produto, id);
    }

    @DeleteMapping("/api/produtos/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

}
