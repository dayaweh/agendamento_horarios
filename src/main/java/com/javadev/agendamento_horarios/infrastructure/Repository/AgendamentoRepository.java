package com.javadev.agendamento_horarios.infrastructure.Repository;

import com.javadev.agendamento_horarios.infrastructure.Entity.AgendamentoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AgendamentoRepository extends JpaRepository<AgendamentoEntity, Long> {

}
