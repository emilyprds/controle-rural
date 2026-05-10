package com.emily.controle_rural.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.emily.controle_rural.model.Funcionarios;

public interface FuncionarioRepository extends JpaRepository<Funcionarios, Long> {
        List<Funcionarios> findByDataAtualBetween(LocalDate inicio, LocalDate fim);

        List<Funcionarios> findByNomeFuncionarioContainingIgnoreCase(String nomeFuncionario);

        @Query("SELECT f FROM Funcionarios f WHERE " +
                        "(:nomeFuncionario IS NULL OR LOWER(f.nomeFuncionario) LIKE LOWER(CONCAT('%', :nomeFuncionario, '%'))) "
                        +
                        "AND (:mes IS NULL OR MONTH(f.dataAdmissaoFuncionario) = :mes) " +
                        "AND (:ano IS NULL OR YEAR(f.dataAdmissaoFuncionario) = :ano)")
        List<Funcionarios> buscarPorMesEAno(
                        @Param("nomeFuncionario") String nomeFuncionario,
                        @Param("mes") Integer mes,
                        @Param("ano") Integer ano);

        List<Funcionarios> findByFuncionarioAtivoTrue();
}
