package com.emily.controle_rural.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.emily.controle_rural.model.Entradas;

public interface EntradaRepository extends JpaRepository<Entradas, Long> {
     List<Entradas> findByDataEntradaBetween(LocalDate inicio, LocalDate fim);

     List<Entradas> findByDescricaoEntradaContainingIgnoreCase(String descricaoEntrada);

     @Query("SELECT e FROM Entradas e WHERE " +
               "(:descricaoEntrada IS NULL OR LOWER(e.descricaoEntrada) LIKE LOWER(CONCAT('%', :descricaoEntrada, '%'))) " +
               "AND (:mes IS NULL OR MONTH(e.dataEntrada) = :mes) " +
               "AND (:ano IS NULL OR YEAR(e.dataEntrada) = :ano)")
     List<Entradas> buscarPorMesEAno(
               @Param("descricaoEntrada") String descricaoEntrada,
               @Param("mes") Integer mes,
               @Param("ano") Integer ano);
}
