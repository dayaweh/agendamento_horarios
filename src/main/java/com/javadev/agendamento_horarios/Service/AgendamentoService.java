package com.javadev.agendamento_horarios.Service;

import com.javadev.agendamento_horarios.infrastructure.Entity.AgendamentoEntity;
import com.javadev.agendamento_horarios.infrastructure.Repository.AgendamentoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service

@RequiredArgsConstructor
/*
Ela cria um construtor automaticamente que recebe como parâmetros todos os atributos
marcados como final (ou @NonNull) da classe. Assim, você não precisa escrever o
construtor à mão.
*/

public class AgendamentoService {

    private final AgendamentoRepository agendamentoRepository;

    public AgendamentoEntity salvarAgendamento(AgendamentoEntity agendamento) {

        // gap de 1 hora pra realizar outro agendamento

        LocalDateTime horaAgendamento = agendamento.getDataHoraAgendamento();
        LocalDateTime horaFinal = agendamento.getDataHoraAgendamento().plusHours(1);

        /*
        Partindo de agendamento.getDataHoraAgendamento():

        getDataHoraAgendamento() é o getter da entidade Agendamento, que devolve
        o LocalDateTime que o cliente escolheu como início. Por exemplo, 2026-12-10T09:00.
        .plusHours(1) soma 1 hora a esse valor e devolve um novo LocalDateTime, 2026-12-10T10:00.
        O metodo não altera o objeto original, porque LocalDateTime é imutável.
        LocalDateTime horaFinal = ... guarda esse resultado na variável.
       */

        return agendamentoRepository.save(agendamento);
    }

}
