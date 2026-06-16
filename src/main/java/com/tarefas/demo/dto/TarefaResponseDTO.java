package com.tarefas.demo.dto;

import com.tarefas.demo.model.StatusTarefa;
import com.tarefas.demo.model.Tarefa;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class TarefaResponseDTO {

    private final Long id;
    private final String titulo;
    private final String descricao;
    private final StatusTarefa status;
    private final LocalDateTime dataVencimento;
    private final LocalDateTime dataConclusao;

    public TarefaResponseDTO(Tarefa tarefa) {
        this.id = tarefa.getId();
        this.titulo = tarefa.getTitulo();
        this.descricao = tarefa.getDescricao();
        this.status = tarefa.getStatus();
        this.dataVencimento = tarefa.getDataVencimento();
        this.dataConclusao = tarefa.getDataConclusao();
    }
}
