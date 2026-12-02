package com.javadev.agendamento_horarios.infrastructure.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="tb_agendamento")
public class AgendamentoEntity {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;
    private String servico;
    private String profissional;

    // import java.time.LocalDateTime; - Aprendizado

    /*
    *import java.time.LocalDateTime; importa a classe LocalDateTime do pacote
    * java.time. Esse pacote foi introduzido no Java 8 para trabalhar com datas e horas,
    *  substituindo as classes antigas java.util.Date e Calendar, que eram difíceis de
    *  usar. A LocalDateTime representa uma data e hora sem fuso horário, por exemplo
    *  2026-12-02T14:42. É útil para compromissos, prazos e registros locais, em que
    * o fuso não importa.
    *
    */
    private LocalDateTime dataHoraAgendamento;
    private String cliente;

    private LocalDateTime dataInsercao = LocalDateTime.now(); // now(): cria um objeto com a data e hora atuais.
    private String telefoneCliente;
}
