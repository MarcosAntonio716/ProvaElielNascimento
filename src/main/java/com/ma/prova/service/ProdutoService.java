package com.ma.prova.service;

import com.ma.prova.model.Produto;
import com.ma.prova.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository repository;

    public Produto save(Produto produto){
        return repository.save(produto);
    }

    public List<Produto> findAll(){
        return repository.findAll();
    }

    public Optional<Produto> findById(Long id){
        return repository.findById(id);
    }

    public Produto update(Produto produto, Long id){
        Produto response = repository.findById(id).get();
        response.setNome(produto.getNome());
        response.setDescricao(produto.getDescricao());
        response.setStatus(produto.getStatus());

        return repository.save(response);
    }

    public void delete(Long id){
        repository.deleteById(id);
    }

}
