package com.emily.controle_rural.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.emily.controle_rural.model.Produtos;

public interface ProdutoRepository extends JpaRepository<Produtos, Long> {
    List<Produtos> findByDataProdutoBetween(LocalDate inicio, LocalDate fim);
   List<Produtos> findByDescricaoProdutoContainingIgnoreCase(String descricaoProduto);

@Query("SELECT p FROM Produtos p WHERE " +
       "(:descricaoProduto IS NULL OR LOWER(p.descricaoProduto) LIKE LOWER(CONCAT('%', :descricaoProduto, '%'))) " +
       "AND (:mes IS NULL OR MONTH(p.dataProduto) = :mes) " +
       "AND (:ano IS NULL OR YEAR(p.dataProduto) = :ano)")
List<Produtos> buscarPorMesEAno(
        @Param("descricaoProduto") String descricaoProduto, 
        @Param("mes") Integer mes, 
        @Param("ano") Integer ano);
}
