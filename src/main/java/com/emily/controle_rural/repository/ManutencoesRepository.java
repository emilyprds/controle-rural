package com.emily.controle_rural.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.emily.controle_rural.model.Manutencoes;

import java.time.LocalDate;
import java.util.List;

public interface ManutencoesRepository extends JpaRepository<Manutencoes, Long> {


    long countByStatusManutencao(String status);

    List<Manutencoes> findByStatusManutencao(String status);

    List<Manutencoes> findByDataManutencaoBetween(LocalDate inicio, LocalDate fim);

    List<Manutencoes> findByNomeManutencaoContainingIgnoreCase(String descricaoManutencao);

    // busca específica para Mês e Ano
@Query("SELECT m FROM Manutencoes m WHERE " +
       "(:desc IS NULL OR LOWER(m.descricaoManutencao) LIKE LOWER(CONCAT('%', :desc, '%'))) AND " +
       "(:mes IS NULL OR MONTH(m.dataManutencao) = :mes) AND " +
       "(:ano IS NULL OR YEAR(m.dataManutencao) = :ano)")
List<Manutencoes> buscarPorMesEAno(
    @Param("desc") String desc, 
    @Param("mes") Integer mes, 
    @Param("ano") Integer ano
);
}
