package com.tarefas.demo.model;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class TarefaRequest {
    private String titulo;
    private String descricao;
    private LocalDateTime dataVencimento;
}
