package com.projetoLoginIzabele.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetoLoginIzabele.entity.Login;
import com.projetoLoginIzabele.entity.Produtos;

public interface ProdutosRepository extends JpaRepository<Produtos, Long> {

}
