package com.api.tarefas.repository;

import com.api.tarefas.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
    
    // Métodos de consulta personalizados (opcionais)
    List<Tarefa> findByResponsavel(String responsavel);
    
    List<Tarefa> findByDataEntregaBetween(LocalDate dataInicio, LocalDate dataFim);
    
    List<Tarefa> findByDataEntregaBefore(LocalDate data);
}