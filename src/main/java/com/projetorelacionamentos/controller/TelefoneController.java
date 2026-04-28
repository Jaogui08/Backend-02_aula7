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

import com.projetorelacionamentos.entity.Telefone;
import com.projetorelacionamentos.service.TelefoneService;

@RestController
@RequestMapping("/phone")
public class TelefoneController {
	private final TelefoneService telefoneService;

	public TelefoneController(TelefoneService telefoneService) {
		this.telefoneService = telefoneService;
	}
	
	@GetMapping("/")
	public ResponseEntity<List<Telefone>> findAllPhones() {
		List<Telefone> phones = telefoneService.findAllPhones();
		return ResponseEntity.ok(phones);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Telefone> findPhoneById(@PathVariable Long id) {
		Telefone phone = telefoneService.findPhoneById(id);
		if (phone != null) {
			return ResponseEntity.ok(phone);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@PostMapping("/")
	public ResponseEntity<Telefone> savePhone(@RequestBody Telefone telefone) {
		Telefone saveClient = telefoneService.savePhone(telefone);
		return ResponseEntity.status(HttpStatus.CREATED).body(saveClient);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Telefone> updatePhone(@RequestBody Telefone telefone, @PathVariable Long id) {
		Telefone updPhone = telefoneService.updatePhone(id, telefone);
		if (updPhone != null) {
			return ResponseEntity.ok(updPhone);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Telefone> deletePhone(@PathVariable Long id) {
		boolean delPhone = telefoneService.deletePhone(id);
		if (delPhone) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}
