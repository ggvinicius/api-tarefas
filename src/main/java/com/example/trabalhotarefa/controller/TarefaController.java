package com.example.trabalhotarefa.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.trabalhotarefa.model.Tarefa;
import com.example.trabalhotarefa.repository.TarefaRepository;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {

	private final TarefaRepository repository;

	TarefaController(TarefaRepository tarefaRepository) {
		this.repository = tarefaRepository;
	}

	@GetMapping
	public List<Tarefa> listarTodas() {
		return repository.findAll();
	}

	@GetMapping("/{id}")
	public ResponseEntity<Tarefa> buscarPorId(@PathVariable long id) {
		return repository.findById(id).map(record -> ResponseEntity.ok().body(record))
				.orElse(ResponseEntity.notFound().build());
	}

	@PostMapping
	public Tarefa criar(@RequestBody Tarefa tarefa) {
		return repository.save(tarefa);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Tarefa> atualizar(@PathVariable long id, @RequestBody Tarefa tarefa) {
		return repository.findById(id).map(record -> {
			record.setNome(tarefa.getNome());
			record.setDataEntrega(tarefa.getDataEntrega());
			record.setResponsavel(tarefa.getResponsavel());
			Tarefa atualizada = repository.save(record);
			return ResponseEntity.ok().body(atualizada);
		}).orElse(ResponseEntity.notFound().build());
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> deletar(@PathVariable long id) {
		return repository.findById(id).map(record -> {
			repository.deleteById(id);
			return ResponseEntity.ok().build();
		}).orElse(ResponseEntity.notFound().build());
	}
}