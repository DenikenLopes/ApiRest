package com.tarefa.api_rest.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tarefa.api_rest.entity.TarefaModel;
import com.tarefa.api_rest.entity.service.TarefaService;

@RestController
@RequestMapping("/tarefa")
public class TarefaController {
	
	private final TarefaService service;

    public TarefaController(TarefaService service) {
        this.service = service;
    }

    @GetMapping
    public List<TarefaModel> getAll() {
        return service.getAllTarefas();
    }

    @GetMapping("/{id}")
    public TarefaModel getById(@PathVariable Long id) {
        return service.getTarefaById(id).orElse(null);
    }

    @PostMapping
    public TarefaModel create(@RequestBody TarefaModel tarefas) {
        return service.createTarefa(tarefas);
    }

    @PutMapping("/{id}")
    public TarefaModel update(@PathVariable Long id, @RequestBody TarefaModel tarefas) {
        return service.updateTarefa(id, tarefas);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        boolean removed = service.deleteTarefa(id);
        return removed ? "User deleted" : "User not found";
    }
}
