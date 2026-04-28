package com.projetorelacionamentos.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projetorelacionamentos.entity.Pessoa;
import com.projetorelacionamentos.service.PessoaService;

@RestController
@RequestMapping("/person")
public class PessoaController {
	private final PessoaService pessoaService;

	public PessoaController(PessoaService pessoaService) {
		this.pessoaService = pessoaService;
	}
	
	@GetMapping("/")
	public ResponseEntity<List<Pessoa>> findAllPeople() {
		List<Pessoa> people = pessoaService.findAllPeople();
		return ResponseEntity.ok(people);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Pessoa> findPersonById(@PathVariable Long id) {
		Pessoa person = pessoaService.findPersonById(id);
		if (person != null) {
			return ResponseEntity.ok(person);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@PostMapping("/")
	public ResponseEntity<Pessoa> savePerson(@RequestBody Pessoa pessoa) {
		Pessoa saveClient = pessoaService.savePerson(pessoa);
		return ResponseEntity.status(HttpStatus.CREATED).body(saveClient);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Pessoa> updatePerson(@RequestBody Pessoa pessoa, @PathVariable Long id) {
		Pessoa updPerson = pessoaService.updatePerson(id, pessoa);
		if (updPerson != null) {
			return ResponseEntity.ok(updPerson);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Pessoa> deletePerson(@PathVariable Long id) {
		boolean delPerson = pessoaService.deletePerson(id);
		if (delPerson) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}
