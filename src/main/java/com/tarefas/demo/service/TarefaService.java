package com.tarefas.demo.service;

import com.tarefas.demo.dto.TarefaRequestDTO;
import com.tarefas.demo.dto.TarefaResponseDTO;
import com.tarefas.demo.exception.OperacaoInvalidaException;
import com.tarefas.demo.exception.TarefaNaoEncontradaException;
import com.tarefas.demo.model.StatusTarefa;
import com.tarefas.demo.model.Tarefa;
import com.tarefas.demo.repository.TarefaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TarefaService {

    private final TarefaRepository repository;

    public TarefaService(TarefaRepository repository) {
        this.repository = repository;
    }

    public TarefaResponseDTO criar(TarefaRequestDTO dto) {
        if (dto.getTitulo() == null || dto.getTitulo().isBlank()) {
            throw new IllegalArgumentException("O título é obrigatório.");
        }
        Tarefa tarefa = new Tarefa();
        tarefa.setTitulo(dto.getTitulo());
        tarefa.setDescricao(dto.getDescricao());
        tarefa.setDataVencimento(dto.getDataVencimento());
        return new TarefaResponseDTO(repository.save(tarefa));
    }

    public List<TarefaResponseDTO> listarTodas() {
        return repository.findAll().stream()
                .map(TarefaResponseDTO::new)
                .toList();
    }

    public TarefaResponseDTO buscarPorId(Long id) {
        return new TarefaResponseDTO(buscarEntidade(id));
    }

    public TarefaResponseDTO atualizar(Long id, TarefaRequestDTO dto) {
        if (dto.getTitulo() == null || dto.getTitulo().isBlank()) {
            throw new IllegalArgumentException("O título é obrigatório.");
        }
        Tarefa tarefa = buscarEntidade(id);
        tarefa.setTitulo(dto.getTitulo());
        tarefa.setDescricao(dto.getDescricao());
        tarefa.setDataVencimento(dto.getDataVencimento());
        return new TarefaResponseDTO(repository.save(tarefa));
    }

    public void deletar(Long id) {
        buscarEntidade(id);
        repository.deleteById(id);
    }

    public TarefaResponseDTO concluir(Long id) {
        Tarefa tarefa = buscarEntidade(id);
        tarefa.setStatus(StatusTarefa.CONCLUIDA);
        tarefa.setDataConclusao(LocalDateTime.now());
        return new TarefaResponseDTO(repository.save(tarefa));
    }

    public TarefaResponseDTO reabrir(Long id) {
        Tarefa tarefa = buscarEntidade(id);
        if (tarefa.getStatus() == StatusTarefa.PENDENTE) {
            throw new OperacaoInvalidaException("Tarefa com status PENDENTE não pode ser reaberta.");
        }
        tarefa.setStatus(StatusTarefa.REABERTA);
        tarefa.setDataConclusao(null);
        return new TarefaResponseDTO(repository.save(tarefa));
    }

    private Tarefa buscarEntidade(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new TarefaNaoEncontradaException(id));
    }
}
