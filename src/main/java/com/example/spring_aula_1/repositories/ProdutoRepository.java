package com.example.spring_aula_1.repositories;

import com.example.spring_aula_1.entities.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long>
{

}
