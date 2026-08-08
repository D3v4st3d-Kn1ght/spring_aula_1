package com.example.spring_aula_1.controller;

import com.example.spring_aula_1.entities.Produto;
import com.example.spring_aula_1.services.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController
{
    @Autowired
    private ProdutoService service;

    @GetMapping
    public List<Produto> listar()
    {
        return service.listarTodos();
    }

    @PostMapping
    public String criar(@RequestBody Produto produto)
    {
        service.salvar(produto);
        return "Produto " + produto.getNome() + " criado com sucesso!";
    }

    @PutMapping("/{id}")
    public String atualizar(@PathVariable Long id, @RequestBody Produto produto)
    {
        produto.setId(id);
        service.atualizar(produto);
        return "Produto Atualizado com Sucesso!";
    }

    @DeleteMapping("/{id}")
    public String deletar(@PathVariable Long id)
    {
        service.excluir(id);
        return "Produto Deletado com Sucesso!";
    }
}