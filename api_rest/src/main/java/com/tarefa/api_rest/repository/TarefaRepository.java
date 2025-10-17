package com.tarefa.api_rest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tarefa.api_rest.entity.TarefaModel;


public interface TarefaRepository extends JpaRepository<TarefaModel, Long>{

}
