package com.example.spring_aula_1.services;

import com.example.spring_aula_1.entities.Produto;
import com.example.spring_aula_1.repositories.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService
{
    @Autowired
    private ProdutoRepository repository;

    public List<Produto> listarTodos()
    {
        return repository.findAll();
    }

    public void salvar(Produto produto)
    {
        repository.save(produto);
    }

    public void atualizar(Produto produto)
    {
        repository.save(produto);
    }

    public void excluir(Long id)
    {
        repository.deleteById(id);
    }
}
