package com.tarefa.api_rest.entity.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import com.tarefa.api_rest.entity.TarefaModel;
import com.tarefa.api_rest.repository.TarefaRepository;

@Service
public class TarefaService {
	
	private final TarefaRepository repository;
	
	public TarefaService(TarefaRepository repository) {
		this.repository = repository;
	}
	
	public TarefaModel createTarefa(TarefaModel tarefas) {
		return repository.save(tarefas);
	}
	
	public List<TarefaModel> getAllTarefas() {
		return repository.findAll();
	}
	
	public Optional<TarefaModel> getTarefaById(Long id){
		return repository.findById(id);
	}	
	
	public TarefaModel updateTarefa(Long id, TarefaModel tarefas) {
        return repository.findById(id)
                .map(existing -> {
                    existing.setNome(tarefas.getNome());
                    existing.setDataEntrega(tarefas.getDataEntrega());
                    existing.setResponsavel(tarefas.getResponsavel());
                    return repository.save(existing);
                })
                .orElse(null);
    }
	
	 public boolean deleteTarefa(Long id) {
	        if (repository.existsById(id)) {
	            repository.deleteById(id);
	            return true;
	        }
	        return false;
	 }
		
}