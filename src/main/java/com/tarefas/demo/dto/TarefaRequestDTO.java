package com.tarefas.demo.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class TarefaRequestDTO {
    private String titulo;
    private String descricao;
    private LocalDateTime dataVencimento;
}
