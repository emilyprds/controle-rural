package com.emily.controle_rural.repository;

import com.emily.controle_rural.model.Despesa;
import java.time.LocalDate;
import java.util.List;

// O SEGREDO ESTÁ NESTE IMPORT AQUI EMBAIXO:
import org.springframework.data.domain.Sort; 
import org.springframework.data.jpa.repository.JpaRepository;

public interface DespesaRepository extends JpaRepository<Despesa, Long> {
    // Agora o Sort vai ser do tipo correto (org.springframework.data.domain.Sort)
    
    List<Despesa> findByDataBetween(LocalDate inicio, LocalDate fim, Sort sort);
}